package ganymedes01.etfuturum.client;
import ganymedes01.etfuturum.BrushableBlock;
import ganymedes01.etfuturum.BrushableTile;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;
final class BrushableRenderer extends TileEntitySpecialRenderer<BrushableTile> {
    @Override
    public void render(BrushableTile tile, double x, double y, double z, float partial, int destroyStage, float alpha) {
        ItemStack stack = tile.revealedItem();
        if (stack.isEmpty()) return;

        IBlockState state = tile.getWorld().getBlockState(tile.getPos());
        if (!(state.getBlock() instanceof BrushableBlock)) return;
        int dust = state.getValue(BrushableBlock.DUSTED);
        double distance = (tile.face.getAxisDirection().getOffset() > 0 ? .23 : .25) + .075 * dust;
        int light = tile.getWorld().getCombinedLight(tile.getPos().offset(tile.face), 0);
        float lightX = OpenGlHelper.lastBrightnessX, lightY = OpenGlHelper.lastBrightnessY;
        GlStateManager.pushMatrix();
        try {
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, light & 65535, light >> 16);
            GlStateManager.translate(x + .5 + tile.face.getXOffset() * distance,
                y + .5 + tile.face.getYOffset() * distance, z + .5 + tile.face.getZOffset() * distance);
            GlStateManager.rotate(tile.face.getXOffset() == 0 ? 86 : 176, 0, 1, 0);
            GlStateManager.scale(.5, .5, .5);
            Minecraft.getMinecraft().getRenderItem().renderItem(stack, ItemCameraTransforms.TransformType.FIXED);
        } finally {
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, lightX, lightY);
            GlStateManager.popMatrix();
        }
    }
}
