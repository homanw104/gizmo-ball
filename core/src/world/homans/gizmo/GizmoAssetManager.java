package world.homans.gizmo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;

/**
 * This customized AssetManager includes a loadAllTextures method.
 */
public class GizmoAssetManager extends AssetManager {

    /**
     * The constructor will load all the textures into memory.
     */
    GizmoAssetManager() {
        super();
        loadAllTextures();
    }

    /**
     * Load all textures from ./assets folder into textureMap. The key of the texture is the same as the file name.
     * All the files should be named after their corresponding classname.
     */
    public void loadAllTextures() {
        FileHandle[] files = Gdx.files.local("").list();
        for (FileHandle file : files) {
            this.load(file.name(), Texture.class);
        }
    }
}
