package ganymedes01.etfuturum.client.renderer.block;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/** Emit a source-water surface while keeping the enclosing block and its plant pass intact. */
final class ContainedWaterRenderer {
    private ContainedWaterRenderer() {}

    static boolean render(RenderBlocks renderer, IBlockAccess world, int x, int y, int z) {
        IBlockAccess previous = renderer.blockAccess;
        ShaderMaterial.setWater();
        try {
            renderer.blockAccess = new ContainedWaterAccess(world, x, y, z);
            return renderer.renderBlockLiquid(Blocks.water, x, y, z);
        } finally {
            renderer.blockAccess = previous;
            ShaderMaterial.reset();
        }
    }

    private static final class ShaderMaterial {
        private static final MethodHandle SET, RESET;
        static {
            MethodHandle set = null, reset = null;
            try {
                Class<?> iris = Class.forName("net.coderbot.iris.Iris", false, ContainedWaterRenderer.class.getClassLoader());
                MethodHandles.Lookup lookup = MethodHandles.publicLookup();
                set = lookup.findStatic(iris, "setShaderMaterialOverride", MethodType.methodType(void.class, Block.class, int.class));
                reset = lookup.findStatic(iris, "resetShaderMaterialOverride", MethodType.methodType(void.class));
            } catch (ReflectiveOperationException | LinkageError unavailable) {
                // Vanilla and older renderers still receive the native water geometry.
                set = null;
                reset = null;
            }
            SET = set;
            RESET = reset;
        }

        static void setWater() {
            if (SET == null) return;
            try {
                SET.invokeExact((Block) Blocks.water, 0);
            } catch (Throwable failure) {
                throw new IllegalStateException("Cannot select water shader material", failure);
            }
        }

        static void reset() {
            if (RESET == null) return;
            try {
                RESET.invokeExact();
            } catch (Throwable failure) {
                throw new IllegalStateException("Cannot restore the shader material", failure);
            }
        }
    }
}
