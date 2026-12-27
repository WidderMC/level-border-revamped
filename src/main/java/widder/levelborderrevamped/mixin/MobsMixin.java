package widder.levelborderrevamped.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import widder.levelborderrevamped.Config;

@Mixin(RandomStrollGoal.class)
public class MobsMixin {
    @WrapOperation(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/PathfinderMob;getNoActionTime()I"))
    private int ignoreIdleTime(PathfinderMob mob, Operation<Integer> operation) {
        if (Config.INSTANCE.Enabled) {
            return 0;
        }else {
            return operation.call(mob);
        }
    }
}