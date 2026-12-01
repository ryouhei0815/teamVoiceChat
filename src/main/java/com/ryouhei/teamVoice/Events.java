package com.ryouhei.teamVoice;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = Main.MOD_ID)
public class Events {

    // チーム所属プレイヤーの通常チャットをチームチャット(/teammsg)に置き換える
    @SubscribeEvent
    public static void sendTeamChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();

        // ゲームルールが無効ならそのまま全体チャット
        if (!player.server.getGameRules().getBoolean(ModGameRules.RULE_TEAM_VOICE_CHAT)) {
            return;
        }
        // チーム未所属ならそのまま全体チャット
        if (player.getTeam() == null) {
            return;
        }

        event.setCanceled(true);
        player.server.getCommands().performPrefixedCommand(
                player.createCommandSourceStack(),
                "teammsg " + event.getMessage().getString()
        );
    }
}
