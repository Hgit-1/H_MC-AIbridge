package com.example.aibridge;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.minecraft.server.level.ServerPlayer;

@Mod.EventBusSubscriber
public class ChatListener {

    public static void init() {}

    @SubscribeEvent
    public static void onChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();

        String json = String.format("""
        {
          \"type\": \"chat\",
          \"player\": \"%s\",
          \"uuid\": \"%s\",
          \"message\": \"%s\",
          \"timestamp\": %d
        }
        """,
        player.getGameProfile().getName(),
        player.getUUID(),
        event.getRawText().replace("\"", "\\\""),
        System.currentTimeMillis()
        );

        HttpWorker.enqueue(json);
    }
}
