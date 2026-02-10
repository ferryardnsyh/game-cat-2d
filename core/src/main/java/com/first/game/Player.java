package com.first.game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Player {

    Texture texture;
    Rectangle bounds;

    public Player() {
        texture = new Texture("cat-player.png");
        bounds = new Rectangle(350, 20, 100, 100); // UKURAN PAS
    }

    public void draw(SpriteBatch batch) {
        batch.draw(texture, bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public void dispose() {
        texture.dispose();
    }
}
