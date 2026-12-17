package com.pucan4c.rotp_otw.init;

import com.github.standobyte.jojo.core.JojoRegistries;
import com.github.standobyte.jojo.init.power.ModStands;
import com.github.standobyte.jojo.powersystem.standpower.entity.EntityStandType;
import com.github.standobyte.jojo.powersystem.standpower.type.StandType;
import com.pucan4c.rotp_otw.TheWorldOvaNext;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AddonStands {
    public static final DeferredRegister<StandType> STANDS = DeferredRegister.create(
            JojoRegistries.DEFAULT_STANDS_REG, TheWorldOvaNext.MOD_ID);

    public static final DeferredHolder<StandType, EntityStandType> THE_WORLD_OVA = STANDS.register(
            "the_world_ova", StandInitTheWorldOva::create);

    static {
        ModStands.PLAYER_CAN_GET_FROM_ARROW.add(THE_WORLD_OVA);
    }

    private AddonStands() {
    }
}
