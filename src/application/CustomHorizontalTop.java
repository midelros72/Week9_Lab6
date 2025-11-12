package application;

import javafx.geometry.Insets; 
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class CustomHorizontalTop extends HBox {

    public CustomHorizontalTop(String title) {
        setAlignment(Pos.CENTER);
        setPadding(new Insets(5));
        setStyle("-fx-border-color: blue; -fx-background-color: #f0f8ff;");

        // Load your image
        Image img = new Image(getClass().getResource("Blue_jays.png").toExternalForm());
        ImageView imageView = new ImageView(img);

        // Preserve aspect ratio
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        // Bind image width to HBox width after layout
        widthProperty().addListener((obs, oldVal, newVal) -> {
            imageView.setFitWidth(newVal.doubleValue() - getPadding().getLeft() - getPadding().getRight());
        });

        // Limit height so it doesn't push other content
        imageView.setFitHeight(150);

        getChildren().add(imageView);
    }
}
