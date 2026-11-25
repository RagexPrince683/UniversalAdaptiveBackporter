package ganymedes01.etfuturum.client.renderer.tileentity;

import ganymedes01.etfuturum.tileentities.TileEntityBrushable;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
import org.lwjgl.opengl.GL11;

public final class TileEntityBrushableRenderer extends TileEntitySpecialRenderer {
	@Override public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTicks) {
		TileEntityBrushable brushable = (TileEntityBrushable) tile;
		ItemStack stack = brushable.revealedItem();
		if (stack == null) return;

		ForgeDirection side = ForgeDirection.getOrientation(brushable.face);
		double distance = (side.offsetX + side.offsetY + side.offsetZ > 0 ? .23 : .25) + .075 * brushable.dusted();
		int light = tile.getWorldObj().getLightBrightnessForSkyBlocks(tile.xCoord + side.offsetX,
			tile.yCoord + side.offsetY, tile.zCoord + side.offsetZ, 0);
		float lightX = OpenGlHelper.lastBrightnessX, lightY = OpenGlHelper.lastBrightnessY;
		boolean inFrame = RenderItem.renderInFrame;
		EntityItem item = new EntityItem(tile.getWorldObj(), 0, 0, 0, stack.copy());
		item.hoverStart = 0;
		GL11.glPushMatrix();
		try {
			OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, light & 65535, light >> 16);
			// Frame rendering keeps the item facing the same way with both graphics settings.
			RenderItem.renderInFrame = true;
			GL11.glTranslated(x + .5 + side.offsetX * distance, y + .375 + side.offsetY * distance,
				z + .5 + side.offsetZ * distance);
			GL11.glRotatef(side.offsetX == 0 ? 86 : 176, 0, 1, 0);
			RenderManager.instance.getEntityRenderObject(item).doRender(item, 0, 0, 0, 0, 0);
		} finally {
			RenderItem.renderInFrame = inFrame;
			OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, lightX, lightY);
			GL11.glPopMatrix();
		}
	}
}
