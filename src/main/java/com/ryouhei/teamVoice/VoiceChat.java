package com.ryouhei.teamVoice;

import de.maxhenkel.voicechat.api.ForgeVoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatConnection;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.EntitySoundPacketEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.LocationalSoundPacketEvent;
import de.maxhenkel.voicechat.api.events.SoundPacketEvent;
import de.maxhenkel.voicechat.api.events.StaticSoundPacketEvent;
import net.minecraft.server.level.ServerPlayer;


@ForgeVoicechatPlugin
public class VoiceChat implements VoicechatPlugin {

    @Override
    public String getPluginId() {
        return Main.MOD_ID;
    }

    @Override
    public void registerEvents(EventRegistration registration) {
        // 近接・位置指定・グループ(静的)のすべての音声パケットを対象にする
        registration.registerEvent(EntitySoundPacketEvent.class, this::filterByTeam);
        registration.registerEvent(LocationalSoundPacketEvent.class, this::filterByTeam);
        registration.registerEvent(StaticSoundPacketEvent.class, this::filterByTeam);
    }

    // 送信者と受信者のチームが違えば音声を届けない。
    // ただしチーム未所属・スペクテイターの受信者には全員の声を届ける。
    private void filterByTeam(SoundPacketEvent<?> event) {
        VoicechatConnection sender = event.getSenderConnection();
        VoicechatConnection receiver = event.getReceiverConnection();
        // 他プラグインが発した音など、プレイヤー間でない音声は対象外
        if (sender == null || receiver == null) {
            return;
        }

        if (!(sender.getPlayer().getPlayer() instanceof ServerPlayer sendPlayer)
                || !(receiver.getPlayer().getPlayer() instanceof ServerPlayer receivePlayer)) {
            return;
        }

        if (!sendPlayer.server.getGameRules().getBoolean(ModGameRules.RULE_TEAM_VOICE_CHAT)) {
            return;
        }

        // チーム未所属またはスペクテイターの受信者は全員の声が聞こえる
        if (receivePlayer.getTeam() == null || receivePlayer.isSpectator()) {
            return;
        }

        if (sendPlayer.getTeam() != receivePlayer.getTeam()) {
            event.cancel();
        }
    }
}
