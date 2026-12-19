package com.kuliiuu.chatwelcome;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Cfg {

    public static boolean enabled = true;
    public static String text = "";

    public static void load(File f) {
        Configuration c = new Configuration(f);
        c.load();
        enabled = c.getBoolean("Enabled", "general", true, "Enable the mod");
        text = c.getString(
            "Text",
            "general",
            "&fThanks for using &cChat Welcome&f! Make sure to change this message in &cchatwelcome.cfg&f!",
            "Chat message shown after joining. Use & for Minecraft color codes (&a, &l, &r ...)");
        if (c.hasChanged()) c.save();
    }

    public static String formatted() {
        return text.replaceAll("&([0-9a-fk-orA-FK-OR])", "\u00a7$1");
    }
}
