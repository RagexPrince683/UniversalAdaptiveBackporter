package ganymedes01.etfuturum.mixins;

import ganymedes01.etfuturum.entities.ai.FoodEffectControl;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemFood;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.lang.reflect.Field;

@Mixin(value = ItemFood.class, remap = false)
public abstract class FoodEffectMixin implements FoodEffectControl {
    @Unique private static final Field etfu$foodEffect =
        ReflectionHelper.findField(ItemFood.class, new String[]{"potionId", "field_77851_ca"});
    @Unique private static final Field etfu$foodEffectProbability =
        ReflectionHelper.findField(ItemFood.class, new String[]{"potionEffectProbability", "field_77858_cd"});

    @Override
    public void etfu$applyFoodEffect(EntityLivingBase consumer) {
        if (consumer.world.isRemote) return;
        try {
            PotionEffect effect = (PotionEffect) etfu$foodEffect.get(this);
            if (effect != null && consumer.getRNG().nextFloat() < etfu$foodEffectProbability.getFloat(this)) {
                consumer.addPotionEffect(new PotionEffect(effect));
            }
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read ItemFood's potion effect", exception);
        }
    }
}
