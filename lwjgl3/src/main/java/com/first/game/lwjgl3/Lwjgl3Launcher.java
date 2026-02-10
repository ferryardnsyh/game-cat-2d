package com.first.game.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.*;
import com.first.game.MyGdxGame;

public class Lwjgl3Launcher {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Simple LibGDX Game");
        config.setWindowedMode(800, 480);
        new Lwjgl3Application(new MyGdxGame(), config);
    }
}
