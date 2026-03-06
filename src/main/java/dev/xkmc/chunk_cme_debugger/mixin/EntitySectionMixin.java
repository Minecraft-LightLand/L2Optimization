package dev.xkmc.chunk_cme_debugger.mixin;

import dev.xkmc.chunk_cme_debugger.init.ChunkCMEDebugger;
import dev.xkmc.chunk_cme_debugger.util.IEntitySectionExtension;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySection;
import org.apache.logging.log4j.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.atomic.AtomicInteger;

@Mixin(EntitySection.class)
public class EntitySectionMixin<T extends EntityAccess> implements IEntitySectionExtension {

	@Unique
	private volatile AtomicInteger locked = new AtomicInteger();

	@Unique
	@Override
	public void chunkCMEDebuger$lock() {
		locked.incrementAndGet();
	}

	@Inject(method = "add", at = @At("HEAD"))
	public void cme$add(T e, CallbackInfo ci) {
		if (locked.get() > 0) {
			ChunkCMEDebugger.LOGGER.throwing(Level.FATAL, new IllegalStateException("Illegal Entity Add during chunk status update: " + e));
		}
	}

	@Inject(method = "remove", at = @At("HEAD"))
	public void cme$remove(T e, CallbackInfoReturnable<Boolean> cir) {
		if (locked.get() > 0) {
			ChunkCMEDebugger.LOGGER.throwing(Level.FATAL, new IllegalStateException("Illegal Entity Remove during chunk status update: " + e));
		}
	}

	@Unique
	@Override
	public void chunkCMEDebuger$unlock() {
		locked.decrementAndGet();
	}

}
