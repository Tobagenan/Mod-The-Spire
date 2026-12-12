
package thescourgebanemod.relics;

import com.megacrit.cardcrawl.cards.AbstractCard;
import thescourgebanemod.character.MyCharacter;
import thescourgebanemod.util.MyTags;

import static thescourgebanemod.BasicMod.makeID;

public class BladeManual extends BaseRelic {
    public static final String ID = makeID("BladeManual");

    private static final int DAMAGE_BONUS = 3;

    public BladeManual() {
        super(ID, "BladeManual", MyCharacter.Meta.CARD_COLOR,
                RelicTier.UNCOMMON, LandingSound.SOLID);
    }

    @Override
    public float atDamageModify(float damage, AbstractCard card) {
        if (card.hasTag(MyTags.BLADE)) {
            return damage + DAMAGE_BONUS;
        }

        return damage;
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + DAMAGE_BONUS + DESCRIPTIONS[1];
    }
}
