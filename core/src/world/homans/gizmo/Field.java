package world.homans.gizmo;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import world.homans.gizmo.elements.BallElement;
import world.homans.gizmo.elements.BlackHoleElement;
import world.homans.gizmo.elements.FieldElement;

import java.util.ArrayList;
import java.util.List;

public class Field implements ContactListener {

    World world;
    List<FieldElement> elements;

    long gameTime;

    /**
     * Constructor.
     */
    Field() {
        Vector2 gravity = new Vector2(0.0f, -1.0f);
        world = new World(gravity, true);
        world.setContactListener(this);
        elements = new ArrayList<>();
        elements.add(new BlackHoleElement(world, 0, 0));
        elements.add(new BallElement(world, 480, 270));
    }

    public void tick(long msecs, int iterations) {
        float dt = (msecs / 1000.0f) / iterations;

        for (int i = 0; i < iterations; i++) {
//            clearBallContacts();
            world.step(dt, 10, 10);
//            processBallContacts();
        }

        gameTime += msecs;
    }

    /**
     * Render field with SpriteBatch and given textures.
     * @param batch SpriteBatch
     * @param textureStorage TextureStorage used to acquire elements' textures.
     */
    public void renderField(SpriteBatch batch, TextureStorage textureStorage) {
        elements.forEach((element) -> element.draw(batch, textureStorage));
    }

    /**
     * Set the field empty.
     */
    public void resetField() {

    }

    /**
     * Load field with elements.
     * @param elements list of elements
     */
    public void loadField(List<FieldElement> elements) {

    }

    /**
     * Called when two fixtures begin to touch.
     * @param contact Contact
     */
    @Override
    public void beginContact(Contact contact) {

    }

    /**
     * Called when two fixtures cease to touch.
     * @param contact Contact
     */
    @Override
    public void endContact(Contact contact) {

    }

    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {

    }

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {

    }

    public World getBox2DWorld() {
        return world;
    }
}
