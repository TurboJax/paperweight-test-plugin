package my.plugin.hooks;

import java.lang.reflect.Method;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public interface VersionLoader {
  void doSomething(Logger logger);

  static VersionLoader get() {
    return Holder.INSTANCE;
  }

  final class Holder {
    private static final VersionLoader INSTANCE;

    static {
      final VersionLoader hooks;
      String minecraftVersion = minecraftVersionFromServerBuildInfo();
      if (minecraftVersion == null) {
        minecraftVersion = Bukkit.getServer().getMinecraftVersion();
      }
      // You probably want to do something smarter here
      try {
        final String underscored = minecraftVersion.replace(".", "_");
        hooks = (VersionLoader) Class.forName("my.plugin.hooks.paper_" + underscored + ".PaperHooks" + underscored).getDeclaredConstructors()[0].newInstance();
      } catch (final ReflectiveOperationException e) {
        throw new RuntimeException("Could not create PaperHooks for " + minecraftVersion, e);
      }
      INSTANCE = hooks;
    }

    // For bootstrap-time compatibility on applicable versions
    private static @Nullable String minecraftVersionFromServerBuildInfo() {
      try {
        final Class<?> cls = Class.forName("io.papermc.paper.ServerBuildInfo");
        final Method method = cls.getMethod("minecraftVersionId");
        final Object instance = cls.getMethod("buildInfo").invoke(null);
        return (String) method.invoke(instance);
      } catch (final Throwable e) {
        return null;
      }
    }
  }
}
