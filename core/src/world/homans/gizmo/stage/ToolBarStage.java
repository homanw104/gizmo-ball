package world.homans.gizmo.stage;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.Viewport;
import world.homans.gizmo.GizmoAssetManager;

import java.util.*;

/**
 * A Stage contains various button Actors.
 */
public class ToolBarStage extends Stage {

    GizmoAssetManager assetManager;

    /**
     * A class represent a button's name, position and its on click event.
     */
    static class ButtonInfo {

        String name;
        float x;
        float y;
        ClickListener clickListener;

        public ButtonInfo(String name, float x, float y, ClickListener listener) {
            this.name = name;
            this.x = x;
            this.y = y;
            this.clickListener = listener;
        }
    }

    /**
     * Bind input processor to this stage.
     */
    public ToolBarStage(Viewport viewport, GizmoAssetManager assetManager) {
        super(viewport);
        this.assetManager = assetManager;
        Gdx.input.setInputProcessor(this);
    }

    /**
     * Load all buttons into this stage.
     */
    public void loadAllButtons() {
        List<ButtonInfo> buttonInfoList = new ArrayList<>() {{
            add(new ButtonInfo("SelectButton", 20, 485, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("BallButton", 180, 485, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("BlackHoleButton", 20, 434, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("CircleButton", 180, 434, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("TriangleButton", 20, 383, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("SquareButton", 180, 383, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("StraightRailButton", 20, 332, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("CornerRailButton", 180, 332, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("LeftFlipperButton", 20, 281, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("RightFlipperButton", 180, 281, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("GameModeButton", 20, 122, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("DesignModeButton", 20, 71, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("NewLayoutButton", 20, 20, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("OpenLayoutButton", 120, 20, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("SaveLayoutButton", 220, 20, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("EnlargeButton", 898, 478, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("ShrinkButton", 898, 421, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("RotateButton", 898, 364, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
            add(new ButtonInfo("DeleteButton", 898, 18, new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    Gdx.app.log("Button", "Button clicked!");
                }
            }));
        }};

        for (ButtonInfo info : buttonInfoList) {
            Texture upTexture = assetManager.get(info.name + ".png", Texture.class);
            Texture checkedTexture = assetManager.get(info.name + ".png", Texture.class);
            Button.ButtonStyle style = new Button.ButtonStyle();
            style.up = new TextureRegionDrawable(new TextureRegion(upTexture));
            style.checked = new TextureRegionDrawable(new TextureRegion(checkedTexture));
            Button button = new Button(style);
            button.setPosition(info.x, info.y);
            button.addListener(info.clickListener);
            this.addActor(button);
        }
    }
}
