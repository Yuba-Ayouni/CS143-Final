////
// Name: Kevin Kaminski
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Main JavaFX window. Shows a title and navigation buttons at
// the top and swaps between the Estimate, Saved Estimates, and About views.
// The user enters household and school information and the program displays
// their estimated Washington College Grant / College Bound aid on screen.
////
package wasfa.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wasfa.model.EstimateHistory;

public class WasfaApp extends Application {

    private BorderPane root = new BorderPane();
    private EstimateHistory history = new EstimateHistory();
    private EstimateView estimateView;
    private SavedView savedView;

    @Override
    public void start(Stage stage) {
        estimateView = new EstimateView(history);
        savedView = new SavedView(history);

        Label title = new Label("WASFA Financial Aid Estimator");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Button estimateButton = new Button("Estimate Aid");
        Button savedButton = new Button("Saved Estimates");
        Button aboutButton = new Button("About");

        estimateButton.setOnAction(e -> root.setCenter(estimateView));
        savedButton.setOnAction(e -> {
            savedView.refresh();
            root.setCenter(savedView);
        });
        aboutButton.setOnAction(e -> root.setCenter(createAboutView()));

        HBox nav = new HBox(10, estimateButton, savedButton, aboutButton);
        VBox top = new VBox(10, title, nav);
        top.setPadding(new Insets(15));

        root.setTop(top);
        root.setCenter(estimateView);

        stage.setTitle("WASFA Financial Aid Estimator");
        stage.setScene(new Scene(root, 800, 700));
        stage.show();
    }

    private VBox createAboutView() {
        Label heading = new Label("About this estimator");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label text = new Label(
                "Many students from low-income families never apply for state aid because "
                        + "they assume they will not qualify. This tool gives a quick estimate of the "
                        + "Washington College Grant (WA Grant) and College Bound Scholarship for "
                        + "students who file the WASFA.\n\n"
                        + "How it works:\n"
                        + " - WA Grant amount depends on household size, income, and school.\n"
                        + " - College Bound students with a 2.0+ GPA (4-year schools), no felony "
                        + "conviction, and income at or below 65% MFI (or receiving SSI, SNAP, or "
                        + "TANF) get the higher College Bound amount.\n"
                        + " - The yearly amount is split by quarter or semester and scaled by "
                        + "credits enrolled (12+ credits is full time).\n\n"
                        + "Limits: household size is capped at 8, and only SSI, SNAP, and TANF are "
                        + "counted as benefits. This is an estimate only; the school's financial aid "
                        + "office makes the final award.");
        text.setWrapText(true);

        VBox box = new VBox(10, heading, text);
        box.setPadding(new Insets(15));
        return box;
    }

    public static void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}