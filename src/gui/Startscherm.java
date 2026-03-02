package gui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;

public class Startscherm extends Pane{

	
		// TODO Auto-generated method stub
<<<<<<< HEAD

			public Startscherm() {

				Label lblWelkom = new Label("ALHAMBRA DICE GAME");
=======

			public Startscherm() {

				Label lblWelkom = new Label("!!! Welkom !!!"); // <3>

				
>>>>>>> origin/main

				lblWelkom.setLayoutX(230);
				lblWelkom.setLayoutY(10);
				
				Label lblKiesTaal = new Label("Choose your language/ Kies je taal");
				lblKiesTaal.setLayoutX(200);
				lblKiesTaal.setLayoutY(130);
				lblKiesTaal.getStyleClass().add("label"); 
				
				Button bttnNederlands = new Button("Nederlands");
				bttnNederlands.setLayoutX(210);
				bttnNederlands.setLayoutY(180);
				
				
				Button bttnEngels = new Button("Engels");
				bttnEngels.setLayoutX(320);
				bttnEngels.setLayoutY(180);

<<<<<<< HEAD
			/*	Image backgroundImage = new Image("file:AlhambraAchtergrond.avif"); // Gebruik een lokaal bestand
		        BackgroundImage background = new BackgroundImage(
		                backgroundImage,
		                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
		                BackgroundPosition.CENTER,
		                new BackgroundSize(100, 100, true, true, true, false));
		       */

				this.getChildren().addAll(lblWelkom,lblKiesTaal, bttnNederlands, bttnEngels);
				
=======
				

				this.getChildren().addAll(lblWelkom); // <7>
>>>>>>> origin/main
			}
		
	}



