package world.homans.gizmo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.WindowedMean;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import world.homans.gizmo.stage.FieldStage;
import world.homans.gizmo.stage.ToolBarStage;

import java.text.DecimalFormat;

public class GizmoBallGame extends ApplicationAdapter {

    SpriteBatch batch;
    FieldStage fieldStage;
    ToolBarStage toolBarStage;
    GizmoAssetManager assetManager;

    WindowedMean physicsTimeMean = new WindowedMean(10);
    WindowedMean renderTimeMean = new WindowedMean(10);

    long debugTime = TimeUtils.nanoTime();
    boolean loadComplete = false;

    @Override
    public void create() {
        assetManager = new GizmoAssetManager();
        batch = new SpriteBatch();

        // Initialize FieldStage and ToolBarStage with a fit ScalingViewport after assets have done loading.
        ScalingViewport scalingViewport = new ScalingViewport(Scaling.fit, 960, 540);
        fieldStage = new FieldStage(scalingViewport, assetManager);
        toolBarStage = new ToolBarStage(scalingViewport, assetManager);
    }

    @Override
    public void render() {
        // Render if assets has done loading, otherwise, log loading status into the console.
        if (assetManager.update()) {
            ScreenUtils.clear(0, 0, 0, 1);

            // Load buttons if they are not loaded.
            if (!loadComplete) {
                toolBarStage.loadAllButtons();
                loadComplete = true;
            }

            // Calculate physic effects.
            long startPhysics = TimeUtils.nanoTime();
            fieldStage.tick((long)(Gdx.graphics.getDeltaTime() * 3000), 4);
            physicsTimeMean.addValue((TimeUtils.nanoTime() - startPhysics) / 1000000000.0f);

            // Render contents.
            long startRender = TimeUtils.nanoTime();
            batch.begin();
            fieldStage.draw();
            toolBarStage.draw();
            batch.end();
            renderTimeMean.addValue((TimeUtils.nanoTime() - startRender) / 1000000000.0f);

            // Debug output.
            DecimalFormat df = new DecimalFormat("#,##0.000000");
            if (TimeUtils.nanoTime() - debugTime > 1000000000) {
                Gdx.app.log("Gizmo Ball Game", "fps: " + Gdx.graphics.getFramesPerSecond() + ", " +
                        "physics: " + df.format(physicsTimeMean.getMean() * 1000) + "s, " +
                        "rendering: " + df.format(renderTimeMean.getMean() * 1000) + "s");
                debugTime = TimeUtils.nanoTime();
            }
        } else {
            // Display loading percentage in console.
            DecimalFormat df = new DecimalFormat("0.0%");
            float progress = assetManager.getProgress();
            if (TimeUtils.nanoTime() - debugTime > 1000000000) {
                Gdx.app.log("Gizmo Ball Game", "Loading assets: " + df.format(progress));
                debugTime = TimeUtils.nanoTime();
            }
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        fieldStage.dispose();
        toolBarStage.dispose();
        assetManager.dispose();
    }
}
