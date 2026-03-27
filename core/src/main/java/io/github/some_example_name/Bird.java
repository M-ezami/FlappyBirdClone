package io.github.some_example_name;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Vector2;

public class Bird {
    private Circle bird;
    private static float radius =0.4f;
    private TextureRegion texture;
    private static float SPEED = 0.4f;
    boolean ISALIVE ;

    public Bird(TextureRegion texture, Vector2 position) {
        this.texture = texture;
        this.bird = new Circle(position,radius);
    }


    public void reset(Vector2 position){
        this.bird.setPosition(position.x,position.y);
        System.out.println("hit");
    }


    public Circle getBird() {
        return bird;
    }

    public Circle getCircle () {
        return bird;
}

    public static float getRadius() {
        return radius;
    }

    public void move (float delta){
        bird.y = bird.y + delta*SPEED;
    }


    public void draw(SpriteBatch batch){
        batch.draw(
            texture,
            bird.x - radius,
            bird.y - radius,
            radius * 2,
            radius * 2
        );
    }



    }


