package edu.fiuba.algo3.views.audio;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.Map;

public class AudioManager {
    static AudioManager instance;
    Map<String, MediaPlayer> sounds;
    double musicVolume;
    double effectsVolume;

    private AudioManager() {
        HashMap<String, String> files = new HashMap<>();

        files.put("error", "/audios/error.wav");
        files.put("click", "/audios/sonido_click.wav");
        files.put("card_select", "/audios/seleccion_carta.mp3");
        files.put("cards", "/audios/sonido_cartas.mp3");
        files.put("card_deselect", "/audios/deseleccion_carta.mp3");
        files.put("drawSword", "/audios/draw-sword1-44724.mp3");
        files.put("menuMusic", "/audios/audioMenu.mp3");
        files.put("gameMusic", "/audios/audioStartGame.mp3");

        sounds = new HashMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) {
            Media media = new Media(getClass().getResource(file.getValue()).toExternalForm());
            sounds.put(file.getKey(), new MediaPlayer(media));
        }

        sounds.get("menuMusic").setOnEndOfMedia(() -> {
            sounds.get("menuMusic").seek(Duration.ZERO);
            sounds.get("menuMusic").play();
        });

        setEffectsVolume(1.0);
        setMusicVolume(1.0);
    }

    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    public void setEffectsVolume(double volume) {
        effectsVolume = volume;

        sounds.get("error").setVolume(0.9 * volume);
        sounds.get("drawSword").setVolume(0.4 * volume);
        sounds.get("click").setVolume(0.5 * volume);
        sounds.get("card_select").setVolume(0.8 * volume);
        sounds.get("card_deselect").setVolume(0.8 * volume);
        sounds.get("cards").setVolume(0.8 * volume);
    }

    public void setMusicVolume(double volume) {
        musicVolume = volume;
        sounds.get("menuMusic").setVolume(0.2 * volume);
        sounds.get("gameMusic").setVolume(0.1 * volume);
    }

    public void muteEffects(boolean mute) {
        sounds.get("error").setMute(mute);
        sounds.get("drawSword").setMute(mute);
        sounds.get("click").setMute(mute);
        sounds.get("card_select").setMute(mute);
        sounds.get("card_deselect").setMute(mute);
        sounds.get("cards").setMute(mute);
    }

    public void muteMusic(boolean mute) {
        sounds.get("menuMusic").setMute(mute);
    }

    public void playGameMusic(){
        muteMusic(true);
        play("gameMusic");
    }

    public void play(String sound) {
        sounds.get(sound).seek(Duration.ZERO);
        sounds.get(sound).play();
    }

    public double getMusicVolume() {
        return musicVolume;
    }

    public double getEffectsVolume() {
        return effectsVolume;
    }
}
