package gui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class  LoginScherm extends Startscherm {
	public LoginScherm() {
		
		Label lblTitel = new Label("ALHAMBRA DICE GAME");
		Label lblWelkom = new Label("Welkom bij ALhambra geef hieronder je gebruikersnaam en geboortejaar");
		
		Label lblGebruikersnaam = new Label("Gebruikersnaam");
		TextField fieldGebruikersnaam = new TextField();
		Label lblGeboortejaar = new Label("Geboortejaar");
		TextField fieldGeboortejaar = new TextField();
		
		
		Button bttnRegistreren = new Button("Registeren");

		this.getChildren().addAll(lblTitel, fieldGebruikersnaam, fieldGeboortejaar, bttnRegistreren);
		
	}

}

