package my.celium.org.darkmode.fabric;

import my.celium.org.darkmode.client.DarkModeScreen;
import net.minecraft.client.gui.screens.Screen;

/** Kept apart from {@link DarkModeModMenu} so the screen is only loaded when Mycel is there. */
final class DarkModeMenuScreen {
    private DarkModeMenuScreen() {
    }

    static Screen create(Screen parent) {
        return new DarkModeScreen(parent);
    }
}
