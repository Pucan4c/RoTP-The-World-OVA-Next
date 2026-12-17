package com.pucan4c.rotp_otw;

import com.pucan4c.rotp_otw.init.AddonStands;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(TheWorldOvaNext.MOD_ID)
public final class TheWorldOvaNext {
    public static final String MOD_ID = "rotp_otw";

    public TheWorldOvaNext(IEventBus modEventBus, ModContainer modContainer) {
        AddonStands.STANDS.register(modEventBus);
    }
}
