package edu.fiuba.algo3.views.gameViews;

import edu.fiuba.algo3.model.Board;
import edu.fiuba.algo3.model.Player;
import edu.fiuba.algo3.model.Section.Section;
import edu.fiuba.algo3.views.audio.AudioManager;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.List;
import java.util.function.Consumer;

public class SelectSectionView extends VBox {


    private Section selectedSection;

    public SelectSectionView(List<Section> availableSections, Stage stage) {
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);

        Label title = new Label("Seleccioná una sección:");
        title.setStyle("-fx-font-size: 20px; -fx-text-fill: black;");
        this.getChildren().add(title);

        HBox options = new HBox(20);
        options.setAlignment(Pos.CENTER);

        for (Section section : availableSections) {
            Rectangle sectionButton = new Rectangle(100, 60, Color.BURLYWOOD);
            sectionButton.setArcWidth(15);
            sectionButton.setArcHeight(15);
            sectionButton.setStroke(Color.BLACK);
            sectionButton.setStrokeWidth(2);

            Label label = new Label(section.getClass().getSimpleName().replace("Field", ""));
            StackPane stack = new StackPane(sectionButton, label);

            stack.setOnMouseClicked((MouseEvent e) -> {
                AudioManager.getInstance().play("click");
                selectedSection = section;
                stage.close();
            });

            options.getChildren().add(stack);
        }

        this.getChildren().add(options);
    }

    public Section getSelectedSection() {
        return selectedSection;
    }
}
