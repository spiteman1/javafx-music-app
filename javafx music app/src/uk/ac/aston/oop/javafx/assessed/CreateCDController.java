package uk.ac.aston.oop.javafx.assessed;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import uk.ac.aston.oop.javafx.assessed.model.CD;
import uk.ac.aston.oop.javafx.assessed.model.Database;

public class CreateCDController {
	@FXML private TextField title ;
	@FXML private TextField artist;
	@FXML private CheckBox ownedBox;
	@FXML private Label playingTimeLabel;
	@FXML private Slider playingTimeSlider;
	@FXML private Label numberOfTracksLabel;
	@FXML private Slider numberOfTracksSlider;
	@FXML private Stage currentStage;
	
	private Database model;

	public void setDatabase(Database model) {
	    this.model = model;
	}
	
	@FXML public void createPressed() {
		
		CD toAdd= new CD (title.getText(), artist.getText(),(int) numberOfTracksSlider.getValue(),(int )playingTimeSlider.getValue());
		toAdd.setOwn(ownedBox.isSelected());
		model.itemsProperty().add(toAdd);
		title.getScene().getWindow().hide();
	}
	@FXML public void cancelPressed() {
		
		title.getScene().getWindow().hide();
	}
	
	@FXML public void initialize() {
		
		playingTimeSlider.valueProperty().addListener((property, oldValue, newValue) -> {
			playingTimeLabel.setText("Playing time: "+newValue.intValue());
		});
		numberOfTracksSlider.valueProperty().addListener((property, oldValue, newValue) -> {
			numberOfTracksLabel.setText("Number of tracks: "+newValue.intValue());
		});
		
	}
	
}
