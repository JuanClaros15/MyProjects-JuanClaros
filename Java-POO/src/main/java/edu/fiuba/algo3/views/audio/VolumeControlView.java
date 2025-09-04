package edu.fiuba.algo3.views.audio;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class VolumeControlView extends VBox {
    public VolumeControlView() {

        Slider musicSlider = new Slider(0, 10, AudioManager.getInstance().getMusicVolume());
        Label musicLabel = new Label("Music: ");
        Slider effectsSlider = new Slider(0, 2, AudioManager.getInstance().getEffectsVolume());
        Label effectsLabel = new Label("Effects: ");

        HBox musicBox = new HBox(musicLabel, musicSlider);
        HBox effectsBox = new HBox(effectsLabel, effectsSlider);

        getChildren().addAll(musicBox, effectsBox);

        musicSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            AudioManager.getInstance().setMusicVolume((double) newValue);
        });
        effectsSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            AudioManager.getInstance().setEffectsVolume((double) newValue);
        });

        musicLabel.setTextFill(Color.WHITE);
        musicLabel.setFont(new Font("Arial", 18));
        effectsLabel.setTextFill(Color.WHITE);
        effectsLabel.setFont(new Font("Arial", 18));

        musicBox.setAlignment(Pos.CENTER_RIGHT);
        effectsBox.setAlignment(Pos.CENTER_RIGHT);

        musicBox.setOpacity(0.8);
        effectsLabel.setOpacity(0.8);

        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        setMinSize(250, 100);
        setMaxSize(250, 100);
        setStyle("-fx-background-color: #2c2c2c;");
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(Color.WHITE);
        dropShadow.setRadius(10);
        setEffect(dropShadow);

        applySliderStyle(musicSlider);
        applySliderStyle(effectsSlider);
    }

    private void applySliderStyle(Slider slider) {
        slider.getStylesheets().add(getClass().getResource("/css/sliderStyle.css").toExternalForm());
    }
}
