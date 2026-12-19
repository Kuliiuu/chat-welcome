package com.kuliiuu.chatwelcome;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class Msg implements IMessage {

    public String text = "";

    public Msg() {}

    public Msg(String text) {
        this.text = text;
    }

    @Override
    public void fromBytes(ByteBuf b) {
        text = ByteBufUtils.readUTF8String(b);
    }

    @Override
    public void toBytes(ByteBuf b) {
        ByteBufUtils.writeUTF8String(b, text);
    }

    public static class Handler implements IMessageHandler<Msg, IMessage> {

        @Override
        public IMessage onMessage(Msg m, MessageContext ctx) {
            ChatWelcome.serverText = m.text;
            ChatWelcome.serverResponded = true;
            return null;
        }
    }
}
