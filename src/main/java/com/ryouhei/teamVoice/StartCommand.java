package com.ryouhei.teamVoice;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = Main.MOD_ID)
public class StartCommand {

    // /all <message> : チームに関係なく全員にメッセージを送る
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("all")
                .then(Commands.argument("message", StringArgumentType.greedyString())
                        .executes(ctx -> {
                            CommandSourceStack source = ctx.getSource();
                            ServerPlayer sender = source.getPlayer();

                            if (sender == null) {
                                source.sendFailure(Component.literal("§cこのコマンドはプレイヤーのみ使用できます"));
                                return 0;
                            }

                            Component message = Component.literal("<" + sender.getDisplayName().getString() + "> "
                                    + StringArgumentType.getString(ctx, "message"));
                            for (ServerPlayer player : source.getServer().getPlayerList().getPlayers()) {
                                player.sendSystemMessage(message);
                            }
                            return 1;
                        })
                )
        );
    }
}
