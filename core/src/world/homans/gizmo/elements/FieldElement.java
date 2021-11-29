package world.homans.gizmo.elements;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Actor;
import world.homans.gizmo.stage.FieldStage;

import java.util.Collection;

/**
 * Abstract superclass of all elements in a pinball field.
 * All FieldElements act as an Actor.
 */
public abstract class FieldElement extends Actor {

    /** The Box2D world the element is in. */
    World box2dWorld;

    /** The body representing the element in the Box2D world. */
    Body box2dBody;

    /** Texture used by the asset. */
    Texture texture;

    /** Element ID to be represented in a game save file. */
    String elementID;

    /** Position of the element. */
    float cx, cy;

    /**
     * Construct a FieldElement with the given position, texture and the World it spawns.
     *
     * @param world   world
     * @param texture texture
     * @param cx      x position
     * @param cy      y position
     */
    public FieldElement(World world, Texture texture, float cx, float cy) {
        this.box2dWorld = world;
        this.texture = texture;
        this.cx = cx;
        this.cy = cy;
    }

    /**
     * Called after creation to determine if tick() needs to be called after every frame is simulated. Default returns
     * false, subclasses must override to return true in order for tick() to be called. This is an optimization to
     * avoid needless method calls in the game loop.
     */
    public boolean shouldCallTick() {
        return false;
    }

    /**
     * Called on every update from Field.tick. Subclasses can override to perform additional processing.
     */
    public void tick(FieldStage fieldStage) {

    }

    /**
     * Called when a ball collides with a Body in this element. The default implementation does nothing (allowing objects to bounce
     * off each other normally), subclasses can override (e.g. to apply extra force)
     */
    public void handleCollision(Body ball, Body bodyHit, FieldStage fieldStage) {

    }

    /**
     * Returns this element's ID as specified in the JSON definition, or null if the ID is not specified.
     */
    public String getElementID() {
        return elementID;
    }

    /**
     *
     */
    public Collection<Body> getBodies() {
        return null;
    }

    /**
     * Draw this element with the given SpriteBatch.
     */
    public void draw(SpriteBatch batch) {
        batch.draw(texture, cx, cy);
    }

    /**
     * Draw this element with the given SpriteBatch.
     */
    @Override
    public void draw(Batch batch, float parentAlpha) {
        super.draw(batch, parentAlpha);
        batch.draw(texture, cx, cy);
    }
}
