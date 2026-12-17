package com.pucan4c.rotp_otw.init;

import static com.github.standobyte.jojo.init.power.ModStands.SWITCH_SPECIAL;
import static com.github.standobyte.jojo.init.power.ModStands.USE_SPECIAL;

import org.jetbrains.annotations.ApiStatus;

import com.github.standobyte.jojo.init.power.ModStandAbilities;
import com.github.standobyte.jojo.powersystem.MovesetBuilder;
import com.github.standobyte.jojo.powersystem.ability.controls.InputKey;
import com.github.standobyte.jojo.powersystem.ability.controls.InputMethod;
import com.github.standobyte.jojo.powersystem.standpower.StandStats;
import com.github.standobyte.jojo.powersystem.standpower.StandUnlockableSkill;
import com.github.standobyte.jojo.powersystem.standpower.entity.EntityStandType;

import net.minecraft.resources.ResourceLocation;

public final class StandInitTheWorldOva {
    private StandInitTheWorldOva() {
    }

    @ApiStatus.Internal
    public static EntityStandType create(ResourceLocation id) {
        return new EntityStandType(
                new StandStats.Builder()
                        .power(16)
                        .speed(15)
                        .range(3, 10)
                        .durability(13)
                        .precision(16)
                        .build(),

                new MovesetBuilder()
                        .addHumanoidStandStuff()

                        .addAbility("punch", ModStandAbilities.PUNCH)
                        .addAbility("barrage", ModStandAbilities.BARRAGE)
                        .addAbility("heavy_punch", ModStandAbilities.HEAVY_PUNCH)
                        .addAbility("heavy_charged", ModStandAbilities.HEAVY_CHARGED)
                        .addAbility("guard", ModStandAbilities.GUARD)
                        .addAbility("time_stop", ModStandAbilities.TIME_STOP)
                        .addAbility("time_resume", ModStandAbilities.TIME_RESUME)

                        .makeControlScheme("hotbar")
                        .bind("punch", InputMethod.CLICK, InputKey.LMB)
                        .bind("barrage", InputMethod.HOLD, InputKey.LMB)
                        .bind("heavy_punch", InputMethod.CLICK, InputKey.RMB)
                        .bind("heavy_charged", InputMethod.HOLD, InputKey.RMB)
                        .bind("guard", InputMethod.CLICK, InputKey.MMB)
                        .makeHotbar(0, USE_SPECIAL, SWITCH_SPECIAL)
                        .addToHotbar("time_stop", 0, InputMethod.HOLD)
                        .addHotbarSlotVariation("time_resume", "time_stop", InputKey.Modifier.CONTROL, InputMethod.CLICK)
                        .finalizeControlScheme()

                        .addSkill(StandUnlockableSkill.startingAbility("punch"))
                        .addSkill(StandUnlockableSkill.startingAbility("barrage"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_punch"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_charged"))
                        .addSkill(StandUnlockableSkill.startingAbility("guard").setIncomplete())
                        .addSkill(StandUnlockableSkill.unlockableAbility("time_stop", 500)
                                .setIncomplete()
                                .withAbility("time_resume"))
                        .addManualControlSkill()
                        .addSkill(new StandUnlockableSkill("item_use").setIsStartingSkill()),

                id)
                .standDimensions(0.85F, 2.35F)
                .discTooltipWIP()
                .init(stand -> stand.discStoryPartPriority = 10);
    }
}
