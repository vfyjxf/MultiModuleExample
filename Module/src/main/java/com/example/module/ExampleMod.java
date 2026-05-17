package com.example.module;

import com.example.lib.ExampleLib;
import net.neoforged.fml.common.Mod;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod("module")
public class ExampleMod {
    public ExampleMod() {
        System.out.println("Hello:" + ExampleLib.MODID);
    }
}
