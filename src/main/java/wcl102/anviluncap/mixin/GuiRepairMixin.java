package wcl102.anviluncap.mixin;

import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(Side.CLIENT)
@Mixin(GuiRepair.class)
public abstract class GuiRepairMixin extends GuiContainer implements IContainerListener {

    @Shadow
    @Final
    private ContainerRepair anvil;

    @Shadow
    @Final
    private  InventoryPlayer playerInventory;

    public GuiRepairMixin(Container inventorySlotsIn) {
        super(inventorySlotsIn);
    }

    @Inject(method = "drawGuiContainerForegroundLayer", at = @At("HEAD"), cancellable = true)
    public void drawGuiContainerForegroundLayer(int k, int l, CallbackInfo ci) {
        ci.cancel();

        GlStateManager.disableLighting();
        GlStateManager.disableBlend();
        this.fontRenderer.drawString(I18n.format("container.repair"), 60, 6, 4210752);

        if (this.anvil.maximumCost > 0) {
            int color = 8453920;
            String s = I18n.format("container.repair.cost", this.anvil.maximumCost);

            if (!this.anvil.getSlot(2).canTakeStack(this.playerInventory.player)) {
                color = 16736352;
            }

            if (this.anvil.getSlot(2).getHasStack()) {
                int j = -16777216 | (color & 16579836) >> 2;
                int k2 = this.xSize - 8 - this.fontRenderer.getStringWidth(s);

                if (this.fontRenderer.getUnicodeFlag()) {
                    drawRect(k2 - 3, 65, this.xSize - 7, 77, -16777216);
                    drawRect(k2 - 2, 66, this.xSize - 8, 76, -12895429);
                }
                else {
                    this.fontRenderer.drawString(s, k2, 68, j);
                    this.fontRenderer.drawString(s, k2 + 1, 67, j);
                    this.fontRenderer.drawString(s, k2 + 1, 68, j);
                }
                this.fontRenderer.drawString(s, k2, 67, color);
            }
        }
        GlStateManager.enableLighting();
    }
}
