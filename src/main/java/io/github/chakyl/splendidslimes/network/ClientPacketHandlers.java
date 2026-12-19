package io.github.chakyl.splendidslimes.network;

import io.github.chakyl.splendidslimes.screen.SlimepediaScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class ClientPacketHandlers {
    private ClientPacketHandlers() {}

    public static void handleOpenSlimepedia(ClientBoundOpenSlimepediaScreenPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            Minecraft.getInstance().setScreen(new SlimepediaScreen(packet.unlockedSlimeBreeds()));
        });
    }
}