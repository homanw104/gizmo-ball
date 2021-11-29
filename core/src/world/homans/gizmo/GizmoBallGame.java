package world.homans.gizmo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.WindowedMean;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;

public class GizmoBallGame extends ApplicationAdapter {

    long startTime = TimeUtils.nanoTime();
    TextureStorage textureStorage;
    SpriteBatch batch;
    Field field;

    WindowedMean physicsTimeMean = new WindowedMean(10);
    WindowedMean renderTimeMean = new WindowedMean(10);

    @Override
    public void create() {
        textureStorage = new TextureStorage();
        batch = new SpriteBatch();
        field = new Field();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0, 1);

        // Calculate physic effects.
        long startPhysics = TimeUtils.nanoTime();
        field.tick((long)(Gdx.graphics.getDeltaTime() * 1000), 4);

        // Render contents.
        batch.begin();
        field.renderField(batch, textureStorage);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        textureStorage.disposeAllTextures();
    }
}
