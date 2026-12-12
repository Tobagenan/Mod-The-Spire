
package thescourgebanemod.util;

import basemod.interfaces.PostBattleSubscriber;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import thescourgebanemod.relics.NotchedBarrel;

public class LoadTracker implements PostBattleSubscriber {

    public static int loadCount = 0;

    public static void onOrbChanneled(AbstractOrb orb) {
        loadCount++;

        if (AbstractDungeon.player != null &&
                AbstractDungeon.player.hasRelic(NotchedBarrel.ID)) {

            NotchedBarrel relic = (NotchedBarrel)
                    AbstractDungeon.player.getRelic(NotchedBarrel.ID);

            relic.orbChanneled();

        }
    }

    public static void reset() {
        loadCount = 0;
    }

    @Override
    public void receivePostBattle(AbstractRoom room) {
        reset();
    }
}
