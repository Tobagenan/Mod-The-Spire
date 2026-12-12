
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import thescourgebanemod.character.MyCharacter;

import static thescourgebanemod.BasicMod.makeID;

public class HollowedCrown extends BaseRelic {
    public static final String ID = makeID("HollowedCrown");

    private int strengthGained = 0;

    public HollowedCrown() {
        super(ID, "HollowedCrown", MyCharacter.Meta.CARD_COLOR,
                RelicTier.UNCOMMON, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        strengthGained = 0;
    }

    @Override
    public void onExhaust(com.megacrit.cardcrawl.cards.AbstractCard card) {
        flash();
        addToBot(new RelicAboveCreatureAction(
                AbstractDungeon.player, this));

        strengthGained++;

        addToBot(new ApplyPowerAction(
                AbstractDungeon.player,
                AbstractDungeon.player,
                new StrengthPower(AbstractDungeon.player, 1),
                1
        ));
    }

    @Override
    public void atTurnStart() {
        strengthGained = 0;
    }

    @Override
    public void atTurnStartPostDraw() {
        if (strengthGained > 0) {
            addToBot(new ReducePowerAction(
                    AbstractDungeon.player,
                    AbstractDungeon.player,
                    StrengthPower.POWER_ID,
                    strengthGained
            ));

            strengthGained = 0;
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
