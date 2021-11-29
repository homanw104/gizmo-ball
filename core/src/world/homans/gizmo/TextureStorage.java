package world.homans.gizmo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;
import java.util.Map;

public class TextureStorage {

    Map<String, Texture> textureMap;

    /**
     * The constructor method load all the textures into memory.
     */
    TextureStorage() {
        loadAllTextures();
    }

    /**
     * Load all textures from ./assets folder into textureMap. The key of the texture is the same as the file name.
     * All the files should be named after their corresponding classname.
     */
    public void loadAllTextures() {
        textureMap = new HashMap<>();
        FileHandle[] files = Gdx.files.local("").list();
        for (FileHandle file : files) {
            textureMap.put(file.nameWithoutExtension(), new Texture(Gdx.files.internal(file.name())));
        }
    }

    /**
     * Dispose all textures loaded by calling Texture::dispose() method.
     */
    public void disposeAllTextures() {
        textureMap.forEach((name, texture) -> texture.dispose());
        textureMap.clear();
    }

    /**
     * Get specific Texture by its key.
     * @param name key of the texture.
     * @return corresponding Texture object that has already loaded.
     */
    public Texture getTexture(String name) {
        return textureMap.get(name);
    }
}
