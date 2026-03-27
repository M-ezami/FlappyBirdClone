package io.github.some_example_name;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class TubePair {

    private Rectangle bottomTube;
    private Rectangle topTube;

    private float x;

    private static final float WIDTH = 2f;
    private static final float GAP = 2f;
    private static final float SPEED = 7.0f;
    private float bottomHeight;
    private TextureRegion textureRegion;
    private float worldHeight;
    private float topY;
    private float topHeight;

    public TubePair(float x, float bottomHeight, TextureRegion textureRegion) {
        this.worldHeight = GDXGAME.WORLD_HEIGHT;
        this.bottomHeight = bottomHeight;
        this.x = x;
        this.textureRegion = textureRegion;


        bottomTube = new Rectangle(x, 0, WIDTH, bottomHeight);


        topY = bottomHeight + GAP;
        topHeight = worldHeight - topY;

        topTube = new Rectangle(x, topY, WIDTH, topHeight);
    }

    public void move(float delta) {
        float movement = SPEED * delta;

        x -= movement;
        System.out.println(x);
        bottomTube.x = x;
        topTube.x = x;
    }

    public void setX(float x) {
        this.x = x;
        bottomTube.x = x;
        topTube.x = x;
    }

    public void setRandomHeight() {
        this.bottomHeight = MathUtils.random(1f, 5f);

        bottomTube.height = bottomHeight;

        topY = bottomHeight + GAP;
        topHeight = worldHeight - topY;

        topTube.y = topY;
        topTube.height = topHeight;
    }


    public float getX() {
        return x;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(textureRegion,
            bottomTube.x, bottomTube.y,
            bottomTube.width, bottomTube.height);

        batch.draw(textureRegion,
            topTube.x, topTube.y,
            topTube.width, topTube.height);
    }

    public Rectangle getTopTube() {
        return topTube;
    }

    public Rectangle getBottomTube() {
        return bottomTube;
    }
}
