package world.homans.gizmo.elements;

import com.badlogic.gdx.physics.box2d.World;

public class BlackHoleElement extends FieldElement {

    /**
     * Construct a FieldElement with given position and the World it spawns.
     *
     * @param world world
     * @param cx x position
     * @param cy y position
     */
    public BlackHoleElement(World world, float cx, float cy) {
        super(world, cx, cy);
    }
}
