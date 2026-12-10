////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: The Estimate Aid screen. Collects the student's information
// in a form, validates it, and shows the estimated aid, a comparison across
// all schools, or saves the estimate to the history list.
////
package wasfa.ui;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import wasfa.model.AidEstimate;
import wasfa.model.Benefit;
import wasfa.model.EstimateHistory;
import wasfa.model.School;
import wasfa.model.SchoolCatalog;
import wasfa.model.StudentProfile;
import wasfa.model.Term;
import wasfa.model.WasfaCalculator;

public class EstimateView extends VBox {

    private EstimateHistory history;

    private TextField nameField = new TextField();
    private ComboBox<String> schoolBox = new ComboBox<>();
    private ComboBox<Term> calendarBox = new ComboBox<>();
    private ComboBox<Integer> householdBox = new ComboBox<>();
    private TextField incomeField = new TextField();
    private TextField creditsField = new TextField();
    private TextField gpaField = new TextField();
    private CheckBox collegeBoundCheck = new CheckBox("I signed up for College Bound in middle school");
    private CheckBox felonyCheck = new CheckBox("I have a felony conviction");
    private CheckBox ssiCheck = new CheckBox("SSI");
    private CheckBox snapCheck = new CheckBox("SNAP");
    private CheckBox tanfCheck = new CheckBox("TANF");
    private TextArea outputArea = new TextArea();

    public EstimateView(EstimateHistory history) {
        this.history = history;

        for (School school : School.values()) {
            schoolBox.getItems().add(SchoolCatalog.displayName(school));
        }
        calendarBox.getItems().addAll(WasfaCalculator.quarter, WasfaCalculator.semester);
        for (int i = 1; i <= 8; i++) {
            householdBox.getItems().add(i);
        }

        nameField.setPromptText("Example: Fall plan");
        incomeField.setPromptText("Example: 45000");
        creditsField.setPromptText("Example: 15");
        gpaField.setPromptText("Example: 3.2");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.add(new Label("Estimate name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("School:"), 0, 1);
        form.add(schoolBox, 1, 1);
        form.add(new Label("Academic calendar:"), 0, 2);
        form.add(calendarBox, 1, 2);
        form.add(new Label("Household size:"), 0, 3);
        form.add(householdBox, 1, 3);
        form.add(new Label("Yearly household income ($):"), 0, 4);
        form.add(incomeField, 1, 4);
        form.add(new Label("Credits per term:"), 0, 5);
        form.add(creditsField, 1, 5);
        form.add(new Label("High school GPA:"), 0, 6);
        form.add(gpaField, 1, 6);
        form.add(new Label("Benefits received:"), 0, 7);
        form.add(new HBox(15, ssiCheck, snapCheck, tanfCheck), 1, 7);
        form.add(collegeBoundCheck, 1, 8);
        form.add(felonyCheck, 1, 9);

        Button calculateButton = new Button("Calculate");
        Button compareButton = new Button("Compare All Schools");
        Button saveButton = new Button("Save Estimate");
        Button clearButton = new Button("Clear Form");

        calculateButton.setOnAction(e -> handleCalculate());
        compareButton.setOnAction(e -> handleCompare());
        saveButton.setOnAction(e -> handleSave());
        clearButton.setOnAction(e -> clearForm());

        HBox buttons = new HBox(10, calculateButton, compareButton, saveButton, clearButton);

        outputArea.setEditable(false);
        outputArea.setPrefRowCount(10);
        outputArea.setStyle("-fx-font-family: monospace;");

        setSpacing(12);
        setPadding(new Insets(15));
        getChildren().addAll(form, buttons, new Label("Results:"), outputArea);
    }

    private StudentProfile buildProfile() {
        int schoolIndex = schoolBox.getSelectionModel().getSelectedIndex();
        if (schoolIndex < 0) {
            throw new IllegalArgumentException("Please select a school.");
        }
        if (calendarBox.getValue() == null) {
            throw new IllegalArgumentException("Please select quarter or semester.");
        }
        if (householdBox.getValue() == null) {
            throw new IllegalArgumentException("Please select a household size.");
        }

        double income = readNumber(incomeField, "Household income");
        if (income < 0) {
            throw new IllegalArgumentException("Household income cannot be negative.");
        }

        double credits = readNumber(creditsField, "Credits");
        if (credits < 0 || credits > 30) {
            throw new IllegalArgumentException("Credits must be between 0 and 30.");
        }

        double gpa = readNumber(gpaField, "GPA");
        if (gpa < 0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }

        List<Benefit> benefits = new ArrayList<>();
        if (ssiCheck.isSelected()) {
            benefits.add(Benefit.SSI);
        }
        if (snapCheck.isSelected()) {
            benefits.add(Benefit.SNAP);
        }
        if (tanfCheck.isSelected()) {
            benefits.add(Benefit.TANF);
        }

        School school = School.values()[schoolIndex];

        return new StudentProfile(school, householdBox.getValue(), income, credits, gpa,
                collegeBoundCheck.isSelected(), felonyCheck.isSelected(), benefits,
                calendarBox.getValue());
    }

    private double readNumber(TextField field, String fieldName) {
        String text = field.getText().trim().replace("$", "").replace(",", "");
        if (text.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " must be a number.");
        }
    }

    private String getEstimateName() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            name = "Estimate " + (history.size() + 1);
        }
        return name;
    }

    private void handleCalculate() {
        try {
            AidEstimate estimate = new AidEstimate(getEstimateName(), buildProfile());
            outputArea.setText(formatEstimate(estimate));
        } catch (IllegalArgumentException ex) {
            WasfaApp.showError(ex.getMessage());
        }
    }

    private void handleCompare() {
        try {
            List<AidEstimate> results = SchoolCatalog.compareAllSchools(buildProfile());

            StringBuilder text = new StringBuilder();
            text.append(String.format("%-32s %10s %10s %8s%n", "School", "Per term", "Per year", "CB?"));
            for (AidEstimate estimate : results) {
                text.append(String.format("%-32s %10s %10s %8s%n",
                        estimate.getName(),
                        String.format("$%,.0f", estimate.getPerTermAward()),
                        String.format("$%,.0f", estimate.getAnnualAward()),
                        estimate.isCollegeBound() ? "Yes" : "No"));
            }
            outputArea.setText(text.toString());
        } catch (IllegalArgumentException ex) {
            WasfaApp.showError(ex.getMessage());
        }
    }

    private void handleSave() {
        try {
            AidEstimate estimate = new AidEstimate(getEstimateName(), buildProfile());
            history.add(estimate);
            outputArea.setText(formatEstimate(estimate)
                    + "\nSaved as \"" + estimate.getName() + "\". See the Saved Estimates page.");
            nameField.clear();
        } catch (IllegalArgumentException ex) {
            WasfaApp.showError(ex.getMessage());
        }
    }

    private String formatEstimate(AidEstimate estimate) {
        StudentProfile profile = estimate.getProfile();
        String termName = estimate.getTermsPerYear() == 3 ? "quarter" : "semester";

        String text = "Estimate: " + estimate.getName() + "\n"
                + "School: " + SchoolCatalog.displayName(profile.getSchoolChoice()) + "\n"
                + "College Bound award: " + (estimate.isCollegeBound() ? "Yes" : "No") + "\n"
                + String.format("Estimated aid per %s: $%,.0f%n", termName, estimate.getPerTermAward())
                + String.format("Estimated aid per year (%d %ss): $%,.0f%n",
                estimate.getTermsPerYear(), termName, estimate.getAnnualAward());

        if (estimate.getPerTermAward() == 0) {
            text += "\nNo aid estimated. Income may be above 100% MFI, or credits may be "
                    + "below the minimum.\n";
        }
        return text;
    }

    private void clearForm() {
        nameField.clear();
        schoolBox.getSelectionModel().clearSelection();
        calendarBox.getSelectionModel().clearSelection();
        householdBox.getSelectionModel().clearSelection();
        incomeField.clear();
        creditsField.clear();
        gpaField.clear();
        collegeBoundCheck.setSelected(false);
        felonyCheck.setSelected(false);
        ssiCheck.setSelected(false);
        snapCheck.setSelected(false);
        tanfCheck.setSelected(false);
        outputArea.clear();
    }
}