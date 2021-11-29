package world.homans.gizmo.elements;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.World;

public class BlackHoleElement extends FieldElement {

    /**
     * Construct a FieldElement with the given position, texture and the World it spawns.
     *
     * @param world   world
     * @param texture texture
     * @param cx      x position
     * @param cy      y position
     */
    public BlackHoleElement(World world, Texture texture, float cx, float cy) {
        super(world, texture, cx, cy);
    }
}
