package com.kuliiuu.chatwelcome;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;

public class ServerHandler {

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        if (e.player instanceof EntityPlayerMP && Cfg.enabled) {
            ChatWelcome.net.sendTo(new Msg(Cfg.formatted()), (EntityPlayerMP) e.player);
        }
    }
}
