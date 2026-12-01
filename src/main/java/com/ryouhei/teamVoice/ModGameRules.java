package com.ryouhei.teamVoice;

import net.minecraft.world.level.GameRules;


public class ModGameRules {

    // true のとき、ボイスとチャットをチームごとに分離する
    public static final GameRules.Key<GameRules.BooleanValue> RULE_TEAM_VOICE_CHAT =
            GameRules.register("teamVoiceChat", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));

    // Mod初期化時に呼び出してクラスをロードさせる
    public static void init() {}
}
