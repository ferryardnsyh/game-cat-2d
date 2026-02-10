package com.first.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;

public class MyGdxGame extends Game {

    public SpriteBatch batch;
    public Texture image; // opening sesuai permintaan

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png"); // OPENING
        setScreen(new GameScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }
}
