package com.kuliiuu.chatwelcome;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;

@Mod(
    modid = "chatwelcome",
    name = "Chat Welcome",
    version = "1.0.0",
    acceptableRemoteVersions = "*",
    acceptedMinecraftVersions = "[1.7.10]")
public class ChatWelcome {

    @SidedProxy(clientSide = "com.kuliiuu.chatwelcome.ClientProxy", serverSide = "com.kuliiuu.chatwelcome.CommonProxy")
    public static CommonProxy proxy;

    public static SimpleNetworkWrapper net;

    public static volatile boolean serverResponded = false;
    public static volatile String serverText = "";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        Cfg.load(e.getSuggestedConfigurationFile());
        net = NetworkRegistry.INSTANCE.newSimpleChannel("chatwelcome");
        net.registerMessage(Msg.Handler.class, Msg.class, 0, Side.CLIENT);
        proxy.init();
    }
}
