package my.celium.org.darkmode.fabric;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Mod Menu's settings button for Dark Mode opens the Dark Mode screen (themes with previews), not
 * the plain list Mycel gives other mods. Only Mod Menu loads this class. Without Mycel there are no
 * settings, so there is no button; this class must not load Mycel or the screen in that case.
 */
public final class DarkModeModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("mycel")) {
            return parent -> null;
        }
        return DarkModeMenuScreen::create;
    }
}
