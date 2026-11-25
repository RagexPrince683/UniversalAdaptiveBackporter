package ganymedes01.etfuturum.mixins;

import ganymedes01.etfuturum.entities.ai.LookHelperControl;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityLookHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(value = EntityLiving.class, remap = false)
public abstract class LivingLookHelperMixin implements LookHelperControl {
    @Unique private EntityLookHelper etfu$lookHelper;

    @Override
    public void etfu$setLookHelper(EntityLookHelper helper) {
        etfu$lookHelper = Objects.requireNonNull(helper);
    }

    @Inject(method = {"getLookHelper", "func_70671_ap"}, at = @At("HEAD"), cancellable = true)
    private void etfu$getLookHelper(CallbackInfoReturnable<EntityLookHelper> callback) {
        if (etfu$lookHelper != null) callback.setReturnValue(etfu$lookHelper);
    }

    // EntityLiving's AI tick reads the native field directly.
    @Group(name = "etfu$lookTick", min = 1, max = 1)
    @Redirect(method = {"updateEntityActionState", "func_70626_be"},
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/ai/EntityLookHelper;onUpdateLook()V"), require = 0)
    private void etfu$updateLookMcp(EntityLookHelper helper) {
        etfu$tickLookHelper(helper);
    }

    @Group(name = "etfu$lookTick", min = 1, max = 1)
    @Redirect(method = {"updateEntityActionState", "func_70626_be"},
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/ai/EntityLookHelper;func_75649_a()V"), require = 0)
    private void etfu$updateLookSrg(EntityLookHelper helper) {
        etfu$tickLookHelper(helper);
    }

    @Unique
    private void etfu$tickLookHelper(EntityLookHelper helper) {
        (etfu$lookHelper == null ? helper : etfu$lookHelper).onUpdateLook();
    }
}
