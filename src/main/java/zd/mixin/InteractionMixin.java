package zd.mixin;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientPlayerInteractionManager.class)
public abstract class InteractionMixin {
  @Shadow private int blockBreakingCooldown;
  @Inject(method = "tick", at = @At("HEAD"))
  private void zd$reset(CallbackInfo ci) { blockBreakingCooldown = 0; }
}
