package world.homans.gizmo.desktop;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import world.homans.gizmo.GizmoBallGame;

public class DesktopLauncher {

    public static void main(String[] arg) {

        if (StartOnFirstThreadHelper.startNewJvmIfRequired()) {
            return; // Don't execute any code.
        }

        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Gizmo Ball");
        config.setWindowedMode(960, 540);
        new Lwjgl3Application(new GizmoBallGame(), config);
    }
}
