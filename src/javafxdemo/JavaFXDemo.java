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
       Label dayslbl = new Label("days on trip: ");
       TextField daysBox = new TextField();
       grid.add(dayslbl, 0, 0);
       grid.add(daysBox, 1, 0);
       
       
       Label airfarelbl = new Label("ammount of airfare: ");
       TextField airfareBox = new TextField();
       grid.add(airfarelbl, 0, 1);
       grid.add(airfareBox, 1, 1);
       
       
       Label carlbl = new Label("car rental fees: ");
       TextField carBox = new TextField();
       grid.add(carlbl, 0, 2);
       grid.add(carBox, 1, 2);
       
       Label mileslbl = new Label("miles driven: ");
       TextField milesBox = new TextField();
       grid.add(mileslbl, 0, 3);
       grid.add(milesBox, 1, 3);
       
       Label parkinglbl = new Label("parking fees: ");
       TextField parkingBox = new TextField();
       grid.add(parkinglbl, 0, 4);
       grid.add(parkingBox, 1, 4);
       
       Label taxilbl = new Label("taxi charges: ");
       TextField taxiBox = new TextField();
       grid.add(taxilbl, 0, 5);
       grid.add(taxiBox, 1, 5);
        
       Label registrationlbl = new Label("registration fees");
       TextField registrationBox = new TextField();
       grid.add(registrationlbl, 0, 6);
       grid.add(registrationBox, 1, 6);
       
       Label lodginglbl = new Label("lodging charges per night: ");
       TextField lodgingBox = new TextField();
       grid.add(lodginglbl, 0, 7);
       grid.add(lodgingBox, 1, 7);
       
       Label totalExpenseslbl = new Label("");
       grid.add(totalExpenseslbl, 2, 0);
       
       Button btn = new Button("Calculate");
       grid.add(btn, 1, 8);
       
       btn.setOnAction(e -> {
           int days = Integer.parseInt(daysBox.getText());
       double airfare = Double.parseDouble(airfareBox.getText());
       double car = Double.parseDouble(carBox.getText());
       double miles = Double.parseDouble(milesBox.getText());
       double taxi = Double.parseDouble(taxiBox.getText());
       double registration = Double.parseDouble(registrationBox.getText());
       double lodging = Double.parseDouble(lodgingBox.getText());
       
       double totalExpense = airfare + car + taxi + registration + (lodging * days) + (37 * days);
       
       totalExpenseslbl.setText("total expenses: " + totalExpense + "$");
       
       });
        Scene scene = new Scene(grid, 600, 300);
        scene.getStylesheets().add("demo1.css");
        
        primaryStage.setScene(scene);
        
        
        primaryStage.setTitle("JavaFX Application");
        primaryStage.show();
    }
    
}
