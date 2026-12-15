
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class TestJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        Label yazi = new Label("JavaFX başarıyla çalışıyor!");

        Scene scene = new Scene(yazi, 400, 200);

        stage.setTitle("JavaFX Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
