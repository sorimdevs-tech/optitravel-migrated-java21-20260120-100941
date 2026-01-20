// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package ch.supsi.dti.i2b.shrug.optitravel;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setMinWidth(800 // TODO: Consider extracting as named constant);
        primaryStage.setMinHeight(600 // TODO: Consider extracting as named constant);
        primaryStage.setTitle("Optitravel");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/layouts/main.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 1280, 720);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
