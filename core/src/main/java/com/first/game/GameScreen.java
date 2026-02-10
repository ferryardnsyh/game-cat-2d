package com.first.game;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;

public class GameScreen implements Screen {

    final MyGdxGame game;

    Player player;
    Texture fishTexture, heartTexture;

    Array<Rectangle> fishes;

    BitmapFont font;
    int score = 0;
    int lives = 3;

    boolean gameOver = false;
    float spawnTimer = 0;

    GlyphLayout layout = new GlyphLayout();

    // SOUND
    Sound coinSound;
    Sound meowSound;
    Sound gameOverSound;

    public GameScreen(MyGdxGame game) {
        this.game = game;

        player = new Player();

        fishTexture = new Texture("fish-drop.png");
        heartTexture = new Texture("heart.png");

        fishes = new Array<>();

        font = new BitmapFont();
        font.getData().setScale(1.5f);

        // LOAD SOUND (SESUI PERMINTAAN)
        coinSound = Gdx.audio.newSound(Gdx.files.internal("coin.wav"));
        meowSound = Gdx.audio.newSound(Gdx.files.internal("meow.wav"));
        gameOverSound = Gdx.audio.newSound(Gdx.files.internal("game-over.wav"));
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        if (!gameOver) {
            updateGame(delta);
        }

        game.batch.begin();

        // PLAYER
        player.draw(game.batch);

        // IKAN
        for (Rectangle fish : fishes) {
            game.batch.draw(fishTexture, fish.x, fish.y, fish.width, fish.height);
        }

        // SCORE
        font.draw(game.batch, "Score: " + score, 20, 460);

        // LIVES (HEART)
        int heartStartX = 10;
        int heartStartY = 395;
        int heartSize = 32;
        int heartGap = 6;

        for (int i = 0; i < lives; i++) {
            game.batch.draw(
                heartTexture,
                heartStartX + i * (heartSize + heartGap),
                heartStartY,
                heartSize,
                heartSize
            );
        }

        // GAME OVER (CENTER)
        if (gameOver) {
            float centerX = 800 / 2f;
            float centerY = 480 / 2f;

            layout.setText(font, "GAME OVER");
            font.draw(game.batch, layout,
                centerX - layout.width / 2,
                centerY + 40
            );

            layout.setText(font, "PRESS ENTER TO RESTART");
            font.draw(game.batch, layout,
                centerX - layout.width / 2,
                centerY - 10
            );

            layout.setText(font, "PRESS ESC TO MENU");
            font.draw(game.batch, layout,
                centerX - layout.width / 2,
                centerY - 50
            );
        }

        game.batch.end();

        // INPUT SAAT GAME OVER
        if (gameOver) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                game.setScreen(new GameScreen(game));
            }
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                game.setScreen(new GameScreen(game));
            }
        }
    }

    private void updateGame(float delta) {
        // GERAK PLAYER
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            player.bounds.x -= 300 * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            player.bounds.x += 300 * delta;
        }

        player.bounds.x = Math.max(0,
            Math.min(800 - player.bounds.width, player.bounds.x));

        // SPAWN IKAN
        spawnTimer += delta;
        if (spawnTimer > 1f) {
            spawnFish();
            spawnTimer = 0;
        }

        for (int i = fishes.size - 1; i >= 0; i--) {
            Rectangle fish = fishes.get(i);
            fish.y -= 200 * delta;

            // KUCING NANGKAP IKAN → COIN SOUND
            if (fish.overlaps(player.bounds)) {
                score++;
                coinSound.play(0.7f);
                fishes.removeIndex(i);
            }

            // IKAN JATUH → LOVE BERKURANG → MEOW SOUND
            if (fish.y < 0) {
                fishes.removeIndex(i);
                lives--;
                meowSound.play(0.8f);

                if (lives <= 0) {
                    gameOver = true;
                    gameOverSound.play(1.0f);
                }
            }
        }
    }

    private void spawnFish() {
        int fishSize = 48;
        Rectangle fish = new Rectangle(
            (float) Math.random() * (800 - fishSize),
            480,
            fishSize,
            fishSize
        );
        fishes.add(fish);
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        player.dispose();
        fishTexture.dispose();
        heartTexture.dispose();
        font.dispose();

        // DISPOSE SOUND
        coinSound.dispose();
        meowSound.dispose();
        gameOverSound.dispose();
    }
}
