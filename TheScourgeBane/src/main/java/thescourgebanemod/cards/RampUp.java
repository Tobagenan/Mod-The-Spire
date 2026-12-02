package thescourgebanemod.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import thescourgebanemod.character.MyCharacter;
import thescourgebanemod.util.CardStats;
import thescourgebanemod.util.BladeTracker;
import thescourgebanemod.util.MyTags;

public class RampUp extends BaseCard {
    public static final String ID = makeID(RampUp.class.getSimpleName());

    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2
    );

    public RampUp() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int bladeCount = BladeTracker.bladeCount;

        if (bladeCount > 0) {
            addToBot(new ApplyPowerAction(
                    p,
                    p,
                    new StrengthPower(p, bladeCount),
                    bladeCount
            ));
        }
    }

    @Override
    public void applyPowers() {
        int bladeCount = 0;

        for (AbstractCard c : AbstractDungeon.actionManager.cardsPlayedThisCombat) {
            if (c.hasTag(MyTags.BLADE)) {
                bladeCount++;
            }
        }

        this.baseMagicNumber = bladeCount;

        super.applyPowers();

        this.rawDescription = cardStrings.DESCRIPTION;

        if (bladeCount > 0) {
            this.rawDescription += cardStrings.EXTENDED_DESCRIPTION[0] + bladeCount + " Strength.)";
        }

        this.initializeDescription();
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) {
            this.upgradeName();
            this.upgradeBaseCost(1);
        }
    }

    @Override
    public AbstractCard makeCopy() {
        return new RampUp();
    }
}