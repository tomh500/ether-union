package top.luotiany1.ether.compat;
import java.util.Random;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.potion.Potion;
public final class SpiderData implements IEntityLivingData {
    public int field_111105_a;
    public void func_111104_a(Random random) {
        int value = random.nextInt(5);
        field_111105_a = value < 2 ? Potion.moveSpeed.id :
            value == 2 ? Potion.damageBoost.id : value == 3 ? Potion.regeneration.id : Potion.invisibility.id;
    }
}
