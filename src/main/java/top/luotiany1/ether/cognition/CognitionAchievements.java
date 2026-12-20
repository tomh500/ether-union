package top.luotiany1.ether.cognition;

import net.minecraft.init.Items;
import net.minecraft.stats.Achievement;
import net.minecraftforge.common.AchievementPage;

public final class CognitionAchievements {
    public static Achievement boundary, serious, finale;

    public static void init() {
        boundary = new Achievement("achievement.ether_boundary", "ether_boundary", 0, 0, Items.nether_star, null)
            .setSpecial().registerStat();
        serious = new Achievement("achievement.ether_serious", "ether_serious", 2, 0, Items.golden_apple, boundary)
            .setSpecial().registerStat();
        finale = new Achievement("achievement.ether_finale", "ether_finale", 4, 0, Items.skull, serious)
            .setSpecial().registerStat();
        AchievementPage.registerAchievementPage(new AchievementPage("The Ether: Light and Dark", boundary, serious, finale));
    }
}
