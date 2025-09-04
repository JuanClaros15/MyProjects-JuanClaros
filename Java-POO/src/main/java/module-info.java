module edu.fiuba.algo3 {
    requires javafx.controls;
    requires json.simple;
    requires org.jetbrains.annotations;
    requires java.desktop;
    requires com.google.gson;
    exports edu.fiuba.algo3;
    exports edu.fiuba.algo3.views;
    requires java.logging;
    requires javafx.media;

    exports edu.fiuba.algo3.model;
    exports edu.fiuba.algo3.model.Card;
    exports edu.fiuba.algo3.model.Builders;
    exports edu.fiuba.algo3.model.CardsContainer;
    exports edu.fiuba.algo3.views.menu;
    exports edu.fiuba.algo3.views.general;
    exports edu.fiuba.algo3.views.scenes;
    exports edu.fiuba.algo3.views.gameViews;
    exports edu.fiuba.algo3.views.cards;
    exports edu.fiuba.algo3.views.audio;
}