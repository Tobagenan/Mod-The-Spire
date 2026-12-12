package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.FocusPower;
import thescourgebanemod.character.MyCharacter;

import static thescourgebanemod.BasicMod.makeID;

public class NotchedBarrel extends BaseRelic {
    public static final String ID = makeID("NotchedBarrel");

    private static final int ORBS_REQUIRED = 5;

    private int orbsChanneled = 0;

    public NotchedBarrel() {
        super(ID, "NotchedBarrel", MyCharacter.Meta.CARD_COLOR,
                RelicTier.RARE, LandingSound.MAGICAL);
    }

    public void orbChanneled() {
        orbsChanneled++;

        if (orbsChanneled >= ORBS_REQUIRED) {
            orbsChanneled -= ORBS_REQUIRED;

            flash();

            addToBot(new RelicAboveCreatureAction(
                    AbstractDungeon.player, this));

            addToBot(new ApplyPowerAction(
                    AbstractDungeon.player,
                    AbstractDungeon.player,
                    new FocusPower(AbstractDungeon.player, 1),
                    1
            ));
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + ORBS_REQUIRED + DESCRIPTIONS[1];
    }
}