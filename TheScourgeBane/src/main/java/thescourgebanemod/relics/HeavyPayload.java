
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import thescourgebanemod.character.MyCharacter;
import thescourgebanemod.orbs.BigOne;

import static thescourgebanemod.BasicMod.makeID;

public class HeavyPayload extends BaseRelic {
    public static final String ID = makeID("HeavyPayload");

    public HeavyPayload() {
        super(ID, "HeavyPayload", MyCharacter.Meta.CARD_COLOR,
                RelicTier.UNCOMMON, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        flash();

        addToBot(new RelicAboveCreatureAction(
                AbstractDungeon.player, this));

        addToBot(new ChannelAction(new BigOne()));
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
