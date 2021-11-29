package world.homans.gizmo.stage;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.Viewport;
import world.homans.gizmo.GizmoAssetManager;
import world.homans.gizmo.elements.FieldElement;

import java.util.List;

/**
 * A stage contains various field element Actors.
 */
public class FieldStage extends Stage implements ContactListener {

    World world;
    GizmoAssetManager assetManager;

    /**
     * Initializes a new world and set the field empty by calling newField().
     */
    public FieldStage(Viewport viewport, GizmoAssetManager assetManager) {
        super(viewport);
        this.assetManager = assetManager;
        this.newField();
    }

    /**
     * Initializes a new world and set the field empty.
     */
    public void newField() {
        Vector2 gravity = new Vector2(0.0f, -1.0f);
        world = new World(gravity, true);
        world.setContactListener(this);
        this.getRoot().clearChildren();
    }

    /**
     * Load field with elements.
     *
     * @param elements list of elements
     */
    public void loadField(List<FieldElement> elements) {

    }

    /**
     * Called to advance the game's state by the specified number of milliseconds.
     * More iterations produce better accuracy.
     *
     * @param msecs milliseconds to advance
     * @param iterations the number of times to call the Box2D World.step() method
     */
    public void tick(long msecs, int iterations) {
        float dt = (msecs / 1000.0f) / iterations;

        for (int i = 0; i < iterations; i++) {
//            clearBallContacts();
            world.step(dt, 10, 10);
//            processBallContacts();
        }
    }

    /**
     * Called when two fixtures begin to touch.
     *
     * @param contact Contact
     */
    @Override
    public void beginContact(Contact contact) {

    }

    /**
     * Called when two fixtures cease to touch.
     *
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
