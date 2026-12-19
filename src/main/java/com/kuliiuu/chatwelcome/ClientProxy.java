package com.kuliiuu.chatwelcome;

import cpw.mods.fml.common.FMLCommonHandler;

public class ClientProxy extends CommonProxy {

    @Override
    public void init() {
        super.init();
        FMLCommonHandler.instance()
            .bus()
            .register(new ClientHandler());
    }
}
