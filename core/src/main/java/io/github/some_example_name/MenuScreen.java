package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class MenuScreen extends ScreenAdapter {


    private GDXGAME game;
    private Viewport viewport;
    private BitmapFont font;
    private SpriteBatch batch;
    private GlyphLayout layout;

    public MenuScreen(GDXGAME game) {
        this.game = game;
        this.font = game.getFont();
        this.batch = game.getBatch();

    }


    @Override
    public void show(){
        this.viewport = new ScreenViewport();
        this.layout = new GlyphLayout();
        }

    @Override
    public void resize(int width, int height) {
        viewport.update(width,height,true);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);
        if(Gdx.input.isKeyPressed(Input.Keys.SPACE)){
            game.setScreen( new GameScreen(game));
        }

        //This tells the viewport to update the screen and camera settings,
        //Applies any resizing logic (like maintaining aspect ratio)
        //“Make sure the game world is correctly mapped to the screen.”
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        //This line tells your SpriteBatch how to interpret positions when drawing.
        //Without a projection matrix → (x, y) would just be raw screen coordinates you can actually try
        // this out by deleting the line the coordinates would just be wrong

        batch.begin();
        float centerX = viewport.getWorldWidth() / 2;
        float centerY = viewport.getWorldHeight() / 2 +100;
        layout.setText(font ,"Welcome to BREAKOUT!!");
        font.draw(batch,layout,centerX- layout.width/2,centerY);
        centerY-=50;
        layout.setText(font ,"Destroy as many bricks as possible and level up");
        font.draw(batch,layout,centerX- layout.width/2,centerY);
        centerY -=50;
        layout.setText(font ,"Press SPACE to start");
        font.draw(batch,layout,centerX- layout.width/2,centerY);
        batch.end();

    }

    @Override
    public void dispose() {
        super.dispose();
    }
}







