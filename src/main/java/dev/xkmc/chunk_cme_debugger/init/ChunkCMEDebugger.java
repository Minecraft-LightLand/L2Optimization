package dev.xkmc.chunk_cme_debugger.init;

import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(ChunkCMEDebugger.MODID)
@Mod.EventBusSubscriber(modid = ChunkCMEDebugger.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ChunkCMEDebugger {

	public static final String MODID = "chunk_cme_debugger";
	public static final Logger LOGGER = LogManager.getLogger();


	public ChunkCMEDebugger() {
	}

	@SubscribeEvent
	public static void registerCaps(RegisterCapabilitiesEvent event) {
	}

}
