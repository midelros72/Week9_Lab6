package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {

        BorderPane pane = new BorderPane();

        // Top (Custom Horizontal Box with Image)
        CustomHorizontalTop topBar = new CustomHorizontalTop("Top");
        pane.setTop(topBar);

        // Center (Employment Form)
        pane.setCenter(new EmploymentFormPane());

        // Right, Left, Bottom (as required)
        pane.setRight(new CustomPane("Right"));
        pane.setLeft(new CustomPane("Left"));
        pane.setBottom(new CustomBottomPane());

        Scene scene = new Scene(pane, 700, 500);
        primaryStage.setTitle("ShowBorderPane");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
