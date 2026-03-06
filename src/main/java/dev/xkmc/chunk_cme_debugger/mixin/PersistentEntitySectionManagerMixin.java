package dev.xkmc.chunk_cme_debugger.mixin;

import dev.xkmc.chunk_cme_debugger.util.IEntitySectionExtension;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.entity.EntitySectionStorage;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.minecraft.world.level.entity.Visibility;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentEntitySectionManager.class)
public class PersistentEntitySectionManagerMixin {

	@Shadow
	@Final
	EntitySectionStorage sectionStorage;

	@Inject(method = "updateChunkStatus(Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/entity/Visibility;)V",
			at = @At("HEAD"))
	public void l2library$debugCMEStart(ChunkPos pos, Visibility visibility, CallbackInfo ci) {
		sectionStorage.getExistingSectionsInChunk(pos.toLong()).forEach(e -> ((IEntitySectionExtension) e).chunkCMEDebuger$lock());
	}

	@Inject(method = "updateChunkStatus(Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/entity/Visibility;)V",
			at = @At("TAIL"))
	public void l2library$debugCMEEnd(ChunkPos pos, Visibility visibility, CallbackInfo ci) {
		sectionStorage.getExistingSectionsInChunk(pos.toLong()).forEach(e -> ((IEntitySectionExtension) e).chunkCMEDebuger$unlock());
	}

}
