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

                        // The basic punch chain can be expanded in the skill tree.
                        .addAbility("punch", ModStandAbilities.PUNCH)
                        .addAbility("punch2", ModStandAbilities.PUNCH)
                        .addAbility("punch3", ModStandAbilities.PUNCH)
                        .addAbility("punch4", ModStandAbilities.PUNCH)
                        .addAbility("barrage", ModStandAbilities.BARRAGE)
                        .addAbility("heavy_punch", ModStandAbilities.HEAVY_PUNCH)
                        .addAbility("finisher", ModStandAbilities.HEAVY_PUNCH, punch -> punch.initIsFinisher())
                        .addAbility("heavy_charged", ModStandAbilities.HEAVY_CHARGED)

                        // Use RotP's built-in grab subsystem and its context-sensitive punch variants.
                        .addAbility("grab", ModStandAbilities.GRAB)
                        .addAbility("grab_punch", ModStandAbilities.PUNCH, punch -> punch.initIsGrabVariation())
                        .addAbility("grab_barrage", ModStandAbilities.BARRAGE, barrage -> barrage.initIsGrabVariation())
                        .addAbility("grab_heavy_punch", ModStandAbilities.HEAVY_PUNCH,
                                punch -> punch.initIsGrabVariation())
                        .addAbility("grab_finisher", ModStandAbilities.HEAVY_PUNCH, punch -> {
                            punch.initIsGrabVariation();
                            punch.initIsFinisher("grab_heavy_punch");
                        })
                        .addAbility("guard", ModStandAbilities.GUARD)
                        .addAbility("time_stop", ModStandAbilities.TIME_STOP)
                        .addAbility("time_resume", ModStandAbilities.TIME_RESUME)

                        .makeControlScheme("hotbar")
                        .bind("punch", InputMethod.CLICK, InputKey.LMB)
                        .bind("barrage", InputMethod.HOLD, InputKey.LMB)
                        .bind("heavy_punch", InputMethod.CLICK, InputKey.RMB)
                        .bind("heavy_charged", InputMethod.HOLD, InputKey.RMB)
                        .bind("grab", InputMethod.CLICK, InputKey.RMB.withModifier(InputKey.Modifier.CONTROL))
                        .bind("guard", InputMethod.CLICK, InputKey.MMB)
                        .makeHotbar(0, USE_SPECIAL, SWITCH_SPECIAL)
                        .addToHotbar("time_stop", 0, InputMethod.HOLD)
                        .addHotbarSlotVariation("time_resume", "time_stop", InputKey.Modifier.CONTROL,
                                InputMethod.CLICK)
                        .finalizeControlScheme()

                        // Starting moves are immediately usable; successive punches and finishers cost Stand EXP.
                        .addSkill(StandUnlockableSkill.startingAbility("punch").withAbility("punch2"))
                        .addSkill(StandUnlockableSkill.unlockableAbility("punch3", 100)
                                .prerequisiteSkill("punch"))
                        .addSkill(StandUnlockableSkill.unlockableAbility("punch4", 175)
                                .prerequisiteSkill("punch3"))
                        .addSkill(StandUnlockableSkill.startingAbility("barrage"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_punch"))
                        .addSkill(StandUnlockableSkill.unlockableAbility("finisher", 250)
                                .prerequisiteSkill("heavy_punch"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_charged"))

                        // Like Star Platinum and Crazy Diamond, The World can hold a living target and attack it.
                        .addSkill(StandUnlockableSkill.startingAbility("grab")
                                .withAbility("grab_punch", "grab_barrage", "grab_heavy_punch"))
                        .addSkill(StandUnlockableSkill.unlockableAbility("grab_finisher", 300)
                                .prerequisiteSkill("grab", "finisher"))

                        .addSkill(StandUnlockableSkill.startingAbility("guard").setIncomplete())
                        .addSkill(StandUnlockableSkill.unlockableAbility("time_stop", 500)
                                .setIncomplete()
                                .withAbility("time_resume")
                                .prerequisiteSkill("heavy_charged"))
                        .addManualControlSkill()
                        .addSkill(new StandUnlockableSkill("item_use").setIsStartingSkill())
                        .generateSkillTreeUI(layout -> { }),

                id)
                .standDimensions(0.85F, 2.35F)
                .discTooltipWIP()
                .init(stand -> stand.discStoryPartPriority = 10);
    }
}
