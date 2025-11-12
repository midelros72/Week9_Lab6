package application;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import java.time.LocalDate;

public class CustomBottomPane extends HBox {

    public CustomBottomPane() {
        setAlignment(Pos.CENTER);
        setStyle("-fx-border-color: green; -fx-padding: 10;");
        LocalDate today = LocalDate.now();
        Text dateText = new Text("Today's Date: " + today.toString());
        getChildren().add(dateText);
    }
}
