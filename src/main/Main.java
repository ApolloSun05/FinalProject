package main;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;


public class Main extends Application {
	@SuppressWarnings({ "unchecked", "deprecation" })
	@Override
	public void start(Stage stage) {
		InputStream stream = getClass().getResourceAsStream("big.png");
        ImageView topImage = new ImageView(new Image(stream)); 
        topImage.setFitWidth(450);
        topImage.setPreserveRatio(true);

        Button startButton = new Button("Start Ordering!");
        Button instructButton = new Button("Instructions");
        
        startButton.setPrefWidth(150);
        startButton.setPrefHeight(75);
        instructButton.setPrefWidth(150);
        instructButton.setPrefHeight(75);

        HBox buttons = new HBox(20);
        buttons.setAlignment(Pos.BOTTOM_CENTER); 
        buttons.getChildren().addAll(startButton, instructButton);

        VBox layout = new VBox(20);
        layout.getChildren().addAll(topImage, buttons);
        layout.setAlignment(Pos.BASELINE_CENTER);
        
        Scene scene = new Scene(layout, 500, 750);
        stage.setTitle("Sandwich Method");
        stage.setScene(scene); 
        stage.show();
	}
	
	public static void main(String[] args) { 
		launch(); 
	}
}


