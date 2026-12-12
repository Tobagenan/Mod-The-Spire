
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import thescourgebanemod.orbs.PierceB;

import static thescourgebanemod.BasicMod.makeID;

public class EnhancedAmmo extends AmmoSupply {
    public static final String ID = makeID("EnhancedAmmo");

    public EnhancedAmmo() {
        super(ID, "EnhancedAmmo", RelicTier.BOSS, LandingSound.MAGICAL);
    }

    @Override
    protected AbstractOrb makeOrb() {
        return new PierceB();
    }

    @Override
    public boolean canSpawn() {
        // Only offered as a boss relic if you still have the starter
        return AbstractDungeon.player.hasRelic(AmmoSupply.ID);
    }

    @Override
    public void obtain() {
        if (AbstractDungeon.player != null &&
                AbstractDungeon.player.hasRelic(AmmoSupply.ID)) {

            int index = AbstractDungeon.player.relics.indexOf(
                    AbstractDungeon.player.getRelic(AmmoSupply.ID));

            instantObtain(AbstractDungeon.player, index, true);

        } else {
            super.obtain();
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + FIRST_TURN_LOAD
                + DESCRIPTIONS[1] + LOAD_PER_TURN
                + DESCRIPTIONS[2];
    }
}
