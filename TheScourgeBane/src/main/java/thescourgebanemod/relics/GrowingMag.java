
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import thescourgebanemod.character.MyCharacter;

import static thescourgebanemod.BasicMod.makeID;

public class GrowingMag extends BaseRelic {
    public static final String ID = makeID("GrowingMag");

    private int turnCounter = 0;

    public GrowingMag() {
        super(ID, "GrowingMag", MyCharacter.Meta.CARD_COLOR,
                RelicTier.BOSS, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        turnCounter = 0;
    }

    @Override
    public void atTurnStart() {
        turnCounter++;

        if (turnCounter >= 2) {
            turnCounter = 0;

            flash();

            addToBot(new RelicAboveCreatureAction(
                    AbstractDungeon.player, this));

            addToBot(new AbstractGameAction() {
                @Override
                public void update() {
                    AbstractDungeon.player.increaseMaxOrbSlots(1, true);
                    isDone = true;
                }
            });
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
