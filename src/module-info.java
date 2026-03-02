module Alhambra {
	exports persistentie;
	exports test;
	exports cui;
	exports gui;
	exports main;
	exports domein;
	exports testen;
	exports exceptions;

	requires java.logging;
	requires java.sql;
	requires javafx.base;
	requires javafx.controls;
	requires javafx.graphics;
	
	opens main to javafx.graphics;
}