package thescourgebanemod.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import thescourgebanemod.character.MyCharacter;
import thescourgebanemod.powers.GoldPower;
import thescourgebanemod.util.CardStats;

public class LootThatBody extends BaseCard {
    public static final String ID = makeID("LootThatBody");
    private static final CardStats info = new CardStats(
            MyCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );

    public LootThatBody() {
        super(ID, info);
        this.baseMagicNumber = 30;
        this.magicNumber = this.baseMagicNumber;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new ApplyPowerAction(p, p, new GoldPower(p, this.magicNumber), this.magicNumber));
    }

    @Override
    public void upgrade() {
        if (!this.upgraded) {
            this.upgradeName();
            this.upgradeMagicNumber(5);
            this.initializeDescription();
        }
    }

    @Override
    public AbstractCard makeCopy() {
        return new LootThatBody();
    }
}