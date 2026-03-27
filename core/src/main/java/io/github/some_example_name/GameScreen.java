package io.github.some_example_name;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;


//Tubes move left
//When a tube goes off-screen → move it back to the right
//Give it a new random height

//next time logic falling then we done bithc

public class GameScreen extends ScreenAdapter {

    SpriteBatch batch;
    Texture background;
    GDXGAME game;
    Viewport viewport;

    Texture tubeTexture = new Texture(Gdx.files.internal("SimpleStyle1.png"));
    Texture birdTexture = new Texture(Gdx.files.internal("Bird1-2.png"));
    TextureRegion tubeRegion = new TextureRegion(tubeTexture, 128, 80);
    TextureRegion birdTextureRegion = new TextureRegion(birdTexture, 0, 3, 16, 12);
    TextureRegion[][] tubes = tubeRegion.split(32, 80);
    Bird bird;
    TubePair tubePair;
    TubePair secondTubePair;
    float birdStartX;
    float birdStartY;
    Vector2 position;
    private boolean hasStarted = false;

    public GameScreen(GDXGAME game) {
        this.game = game;
        batch = game.getBatch();
        this.viewport = new StretchViewport(GDXGAME.WORLDH_WIDTH, GDXGAME.WORLD_HEIGHT);
        this.background = new Texture(Gdx.files.internal("Background1.png"));
        birdStartX = viewport.getWorldWidth() / 2;
        birdStartY = GDXGAME.WORLD_HEIGHT/2;
         position = new Vector2(birdStartX, birdStartY);
    }

    public void start() {
        if (!hasStarted) {
            createTubePair();
            createBird();
            hasStarted = true;
        }
    }


    public void createBird() {
        bird = new Bird(birdTextureRegion, position);

    }

    public void createTubePair() {
        TextureRegion tubeRegion = tubes[0][1];
        float bottomHeight = 3f;
        float startX = viewport.getWorldWidth();

        tubePair = new TubePair(startX, bottomHeight, tubeRegion);

        secondTubePair = new TubePair(
            startX + 13f,
            bottomHeight,
            tubeRegion
        );
    }


    public void handleBirdMovement(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.SPACE))
            bird.move(delta);
    }



    public void checkCollision() {
        if (Intersector.overlaps(bird.getCircle(), tubePair.getTopTube()) ||
            Intersector.overlaps(bird.getCircle(), tubePair.getBottomTube()) ||
            Intersector.overlaps(bird.getCircle(), secondTubePair.getTopTube()) ||
            Intersector.overlaps(bird.getCircle(), secondTubePair.getBottomTube())) {
            game.setScreen(new MenuScreen(game));
            bird.reset(position);
            hasStarted = false;

        }
    }


    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void movementLoop(float delta) {
        tubePair.move(delta);
        secondTubePair.move(delta);

        tubePair.draw(batch);
        secondTubePair.draw(batch);


        // If first tube goes off screen → move it to the right
        float spacing = 13f;

        if (tubePair.getX() < -5f) {
            tubePair.setX(secondTubePair.getX() + spacing);
            tubePair.setRandomHeight();
        }

        if (secondTubePair.getX() < -5f) {
            secondTubePair.setX(tubePair.getX() + spacing);
            secondTubePair.setRandomHeight();
        }
    }


    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();

        start();
        if (hasStarted) {

            batch.draw(
                background,
                0, 0,
                viewport.getWorldWidth(),
                viewport.getWorldHeight()
            );
            movementLoop(delta);
            bird.draw(batch);
            handleBirdMovement(delta);
            checkCollision();


        }
        batch.end();
    }


}
