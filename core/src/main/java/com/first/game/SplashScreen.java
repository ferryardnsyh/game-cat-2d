package com.first.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;

// Opening / Splash Screen
public class SplashScreen implements Screen {

    private final MyGdxGame game;
    private Texture image;
    private float timer;

    public SplashScreen(MyGdxGame game) {
        this.game = game;
    }

    @Override
    public void show() {
        // INI PERSIS YANG KAMU MINTA
        image = new Texture("libgdx.png");
        timer = 0;
    }

    @Override
    public void render(float delta) {
        timer += delta;

        Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        game.batch.draw(image, 140, 210);
        game.batch.end();

        // Setelah 2 detik masuk game utama
        if (timer > 2f) {
            game.setScreen(new GameScreen(game));
            dispose();
        }
    }

    @Override public void resize(int w, int h) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        image.dispose();
    }
}
