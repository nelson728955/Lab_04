/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javafxdemo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 *
 * @author 6317924
 */
public class JavaFXDemo extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
       GridPane grid = new GridPane();
       grid.setPadding(new Insets(10, 10, 10, 10));
       Label days = new Label("days on trip: ");
       TextField daysBox = new TextField();
       grid.add(days, 0, 0);
       grid.add(daysBox, 1, 0);
       
       
       Label airfare = new Label("ammount of airfare: ");
       TextField airfareBox = new TextField();
       grid.add(airfare, 0, 1);
       grid.add(airfareBox, 1, 1);
       
       
       Label car = new Label("car rental fees: ");
       TextField carBox = new TextField();
       grid.add(car, 0, 2);
       grid.add(carBox, 1, 2);
       
       Label miles = new Label("miles driven: ");
       TextField milesBox = new TextField();
       grid.add(miles, 0, 3);
       grid.add(milesBox, 1, 3);
       
       Label parking = new Label("parking fees: ");
       TextField parkingBox = new TextField();
       grid.add(parking, 0, 4);
       grid.add(parkingBox, 1, 4);
       
       Label taxi = new Label("taxi charges: ");
       TextField taxiBox = new TextField();
       grid.add(taxi, 0, 5);
       grid.add(taxiBox, 1, 5);
        
       Label registration = new Label("registration fees");
       TextField registrationBox = new TextField();
       grid.add(registration, 0, 6);
       grid.add(registrationBox, 1, 6);
       
       Label lodging = new Label("lodging charges per night: ");
       TextField lodgingBox = new TextField();
       grid.add(lodging, 0, 7);
       grid.add(lodgingBox, 1, 7);
       
       Button btn = new Button("Calculate");
       grid.add(btn, 1, 8);
       
        Scene scene = new Scene(grid, 600, 300);
        scene.getStylesheets().add("demo1.css");
        
        primaryStage.setScene(scene);
        
        
        primaryStage.setTitle("JavaFX Application");
        primaryStage.show();
    }
    
}
