package me.senseiwells.replay.mixin.compat.servux;

import fi.dy.masa.servux.network.packet.*;
import me.senseiwells.replay.api.network.RecordablePayload;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(
        value = {
                ServuxEntitiesPacket.class,
                ServuxLitematicaPacket.class,
                ServuxStructuresPacket.class,
                ServuxTweaksPacket.class,
                ServuxDebugPacket.class,
                ServuxHudPacket.class

        },
        remap = false
)
public class ServuxPacketMixin implements RecordablePayload {

        @Override
        public boolean shouldRecord() {
                return false;
        }

        @Override
        public void record(@NotNull FriendlyByteBuf buf) {

        }
}
