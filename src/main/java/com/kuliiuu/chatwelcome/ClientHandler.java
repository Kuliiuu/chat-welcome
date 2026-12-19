package com.kuliiuu.chatwelcome;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientHandler {

    private boolean shown = true;
    private int ticks;

    @SubscribeEvent
    public void onConnect(FMLNetworkEvent.ClientConnectedToServerEvent e) {
        ChatWelcome.serverResponded = false;
        shown = false;
        ticks = 0;
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent e) {
        if (e.phase != TickEvent.Phase.END || shown) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null) return;

        String t;
        if (ChatWelcome.serverResponded) {
            t = ChatWelcome.serverText;
        } else if (++ticks >= 30) {
            t = Cfg.enabled ? Cfg.formatted() : "";
        } else {
            return;
        }
        shown = true;
        if (t != null && !t.isEmpty()) mc.thePlayer.addChatMessage(new ChatComponentText(t));
    }
}
