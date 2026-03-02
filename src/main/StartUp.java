package main;
<<<<<<< Updated upstream


import cui.alhambraApp;
import domein.DomeinController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import gui.LoginScherm;
import gui.Startscherm;

public class StartUp extends Application {
	
		public void start(Stage primaryStage) {
<<<<<<< HEAD
			 

			Scene scene = new Scene(new Startscherm(), 650, 350);
			Pane root = new Pane();
			Scene scene2 = new Scene( new LoginScherm(), 650, 350);
			
			/* BackgroundFill backgroundFill = new BackgroundFill(Color.LIGHTBLUE, null, null);
		        Background background = new Background(backgroundFill);
		        root.setBackground(background);*/
			
			scene.getStylesheets().add(getClass().getResource("/css/styleStart.css").toExternalForm());
=======

			Scene scene = new Scene(new Startscherm(), 650, 350);

			//scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
>>>>>>> origin/main
			primaryStage.setScene(scene);
			primaryStage.setTitle("Alhambra spel");
			primaryStage.show();
			
			
			  
		}
		public static void main(String[] args) {
			launch();
		}
		}
		public static void main(String[] args) {
			launch();
		}
		}

	/*public static void main(String[] args) {
		DomeinController dc = new DomeinController();
		alhambraApp app = new alhambraApp(dc);
		
		app.start();
		

	}*/


=======
 
 
 import cui.AlhambraApp;
 import domein.DomeinController;
 
 public class StartUp {
 
 	public static void main(String[] args) {
 		DomeinController dc = new DomeinController();
 		AlhambraApp app = new AlhambraApp(dc);
 		
 		app.start();
 		
 
 	}
 
 }
>>>>>>> Stashed changes
