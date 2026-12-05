package my.celium.org.darkmode.compat;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;

/** Registering a texture made in code, which differs between Minecraft lines (this copy: 26.4, texture providers). */
public final class Textures {
    private Textures() {
    }

    /** Registers {@code image} as texture {@code id}; the texture manager owns the image from then on. */
    public static void register(Identifier id, String label, NativeImage image) {
        Minecraft.getInstance().getTextureManager().registerProvider(id,
                new ExternalTextureProvider(TextureResources.from2dImage(() -> label, image)));
    }
}
