
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import thescourgebanemod.character.MyCharacter;
import thescourgebanemod.orbs.BasicB;

import static thescourgebanemod.BasicMod.makeID;

public class AmmoSupply extends BaseRelic {
    public static final String ID = makeID("AmmoSupply");

    protected static final int FIRST_TURN_LOAD = 2;
    protected static final int LOAD_PER_TURN = 1;

    protected AbstractOrb makeOrb() {
        return new BasicB();
    }
    private boolean firstTurn = true;

    public AmmoSupply() {
        this(ID, "AmmoSupply", RelicTier.STARTER, LandingSound.MAGICAL);
    }

    protected AmmoSupply(String id, String imageName, RelicTier tier, LandingSound sfx) {
        super(id, imageName, MyCharacter.Meta.CARD_COLOR, tier, sfx);
    }

    @Override
    public void atBattleStart() {
        firstTurn = true;
    }

    @Override
    public void atTurnStart() {
        flash();

        addToBot(new RelicAboveCreatureAction(
                AbstractDungeon.player, this));

        int amount = firstTurn ? FIRST_TURN_LOAD : LOAD_PER_TURN;
        firstTurn = false;

        for (int i = 0; i < amount; i++) {
            addToBot(new ChannelAction(makeOrb()));
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + FIRST_TURN_LOAD
                + DESCRIPTIONS[1] + LOAD_PER_TURN
                + DESCRIPTIONS[2];
    }
}
