package my.plugin.hooks.paper_1_19_4;

import my.plugin.hooks.VersionLoader;
import net.minecraft.SharedConstants;
import org.slf4j.Logger;

public class PaperHooks1_19_4 implements VersionLoader {
  @Override
  public void doSomething(final Logger logger) {
    logger.info(SharedConstants.getCurrentVersion().getName());
  }
}
