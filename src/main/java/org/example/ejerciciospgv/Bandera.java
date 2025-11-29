package org.example.ejerciciospgv;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class BanderaAnimada extends Application {

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        Scene scene = new Scene(root, 400, 400);
        Image astaImage = new Image(getClass().getResource("/asta.png").toExternalForm());
        Image banderaImage = new Image(getClass().getResource("/eu.gif").toExternalForm());
        ImageView astaView = new ImageView(astaImage);
        ImageView banderaView = new ImageView(banderaImage);
        double astaHeight = astaImage.getHeight();
        double banderaHeight = banderaImage.getHeight();
        astaView.setX(20);
        astaView.setY(400 - astaHeight);
        banderaView.setX(20);
        banderaView.setY(400 - banderaHeight);
        root.getChildren().addAll(astaView, banderaView);
        primaryStage.setTitle("Izado de Bandera");
        primaryStage.setScene(scene);
        primaryStage.show();
        Thread hiloAnimacion = new Thread(() -> {
            //415 Porque con 400 no quedaba justo en la parte donde se cuelga la bandera
            double astaTopY = 415 - astaHeight;
            try {
                while (banderaView.getY() > astaTopY) {
                    Platform.runLater(() -> {
                        banderaView.setY(banderaView.getY() - 1);
                    });
                    Thread.sleep(10);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        hiloAnimacion.setDaemon(true);
        hiloAnimacion.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
