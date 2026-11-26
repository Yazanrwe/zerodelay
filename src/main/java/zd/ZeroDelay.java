package zd;
import net.fabricmc.api.ClientModInitializer;
public class ZeroDelay implements ClientModInitializer {
  @Override public void onInitializeClient() { System.out.println("[ZeroDelay] loaded"); }
}
