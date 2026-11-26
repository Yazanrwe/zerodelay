package zd.mixin;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(MinecraftClient.class)
public abstract class ClientMixin {
  @Shadow private int itemUseCooldown;
  @Shadow private int attackCooldown;
  @Inject(method = "tick", at = @At("HEAD"))
  private void zd$reset(CallbackInfo ci) { itemUseCooldown = 0; attackCooldown = 0; }
}
