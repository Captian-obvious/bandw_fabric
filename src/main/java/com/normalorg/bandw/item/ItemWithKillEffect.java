package com.normalorg.bandw.item;
import com.normalorg.bandw.Defiance;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
public class ItemWithKillEffect extends Item {
    public boolean canUseWhenNotInMainHand() {
        return false;
    }
    public ItemWithKillEffect(Settings settings) {
        super(settings);
    };
    public void onKill(LivingEntity target, LivingEntity attacker) {
        Defiance.LOGGER.info("ItemWithKillEffect triggered by " + attacker.getName().getString() + " killing " + target.getName().getString());
    };
}
