package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.model.Section.Section;
import edu.fiuba.algo3.model.SectionSelector;
import edu.fiuba.algo3.views.audio.AudioManager;
import edu.fiuba.algo3.views.gameViews.SelectSectionView;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.List;
import java.util.function.Consumer;

public class SelectSectionController implements SectionSelector {

    @Override
    public Section select(List<Section> availableSections) {
        Stage stage = new Stage();
        stage.initStyle(StageStyle.UNDECORATED);

        SelectSectionView view = new SelectSectionView(availableSections, stage);

        Scene scene = new Scene(view, 400, 200);
        stage.setScene(scene);
        stage.setTitle("Elegí una sección");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();

        return view.getSelectedSection();
    }

}
