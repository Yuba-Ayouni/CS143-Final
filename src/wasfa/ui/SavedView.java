////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: The Saved Estimates screen. Lists saved estimates, lets the
// user filter by school, search by name, remove an estimate, and shows the
// count, average, and highest yearly award of the estimates shown.
////
package wasfa.ui;

import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import wasfa.model.AidEstimate;
import wasfa.model.EstimateHistory;
import wasfa.model.School;
import wasfa.model.SchoolCatalog;

public class SavedView extends VBox {

    private EstimateHistory history;

    private ComboBox<String> filterBox = new ComboBox<>();
    private TextField searchField = new TextField();
    private ListView<AidEstimate> listView = new ListView<>();
    private Label statsLabel = new Label();

    public SavedView(EstimateHistory history) {
        this.history = history;

        filterBox.getItems().add("All schools");
        for (School school : School.values()) {
            filterBox.getItems().add(SchoolCatalog.displayName(school));
        }
        filterBox.getSelectionModel().select(0);
        searchField.setPromptText("Search by name");

        filterBox.setOnAction(e -> refresh());
        searchField.setOnKeyReleased(e -> refresh());

        Button removeButton = new Button("Remove Selected");
        removeButton.setOnAction(e -> handleRemove());

        HBox controls = new HBox(10, new Label("School:"), filterBox, searchField);
        controls.setAlignment(Pos.CENTER_LEFT);

        setSpacing(12);
        setPadding(new Insets(15));
        getChildren().addAll(controls, listView, removeButton, statsLabel);
    }

    public void refresh() {
        School school = null;
        int index = filterBox.getSelectionModel().getSelectedIndex();
        if (index > 0) {
            school = School.values()[index - 1];
        }

        List<AidEstimate> shown = history.filter(school, searchField.getText());
        listView.getItems().setAll(shown);

        if (shown.isEmpty()) {
            statsLabel.setText("No saved estimates to show.");
        } else {
            AidEstimate best = EstimateHistory.highestAward(shown);
            statsLabel.setText(String.format(
                    "Showing %d of %d  |  Average: $%,.0f per year  |  Highest: %s ($%,.0f)",
                    shown.size(), history.size(), EstimateHistory.averageAnnualAward(shown),
                    best.getName(), best.getAnnualAward()));
        }
    }

    private void handleRemove() {
        AidEstimate selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            WasfaApp.showError("Select an estimate in the list to remove.");
            return;
        }
        history.remove(selected);
        refresh();
    }
}