package com.kuliiuu.chatwelcome;

import cpw.mods.fml.common.FMLCommonHandler;

public class CommonProxy {

    public void init() {
        FMLCommonHandler.instance()
            .bus()
            .register(new ServerHandler());
    }
}
