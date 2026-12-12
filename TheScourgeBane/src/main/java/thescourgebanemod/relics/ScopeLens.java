
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.FocusPower;
import thescourgebanemod.character.MyCharacter;

import static thescourgebanemod.BasicMod.makeID;

public class ScopeLens extends BaseRelic {
    public static final String ID = makeID("ScopeLens");

    public ScopeLens() {
        super(ID, "ScopeLens", MyCharacter.Meta.CARD_COLOR,
                RelicTier.COMMON, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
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

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
