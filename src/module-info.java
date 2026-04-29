module ExerJavaGUI {
	requires javafx.controls;
	requires javafx.graphics;
	requires java.desktop;
	requires java.xml;
	requires jdk.internal.le;
	requires javafx.base;
	
	opens main to javafx.base, javafx.graphics, javafx.fxml;
}
