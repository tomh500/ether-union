package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityGuardianAngel;
import top.luotiany1.ether.legacy.entity.ModelAngelWarrior;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderGuardianAngel
extends RenderLiving {
    protected ModelAngelWarrior modelWraithMain;
    protected float field_40296_d;
    private float scale;
    public static EntityGuardianAngel entityWraith;
    private int field_82419_a;
    private static final ResourceLocation nixTextures;

    public RenderGuardianAngel(ModelAngelWarrior modelwraith, float f, float f1) {
        super((ModelBase)modelwraith, f * 2.0f);
        this.modelWraithMain = modelwraith;
        this.field_40296_d = f1;
    }

    public RenderGuardianAngel(ModelAngelWarrior modelwraith, float f) {
        this(modelwraith, f, 1.0f);
        this.scale = 1.0f;
        this.modelWraithMain = modelwraith;
    }

    protected ResourceLocation getNixTextures(EntityGuardianAngel par1EntityOgre) {
        return nixTextures;
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getNixTextures((EntityGuardianAngel)par1Entity);
    }

    protected void preRenderScale(EntityGuardianAngel entitywraith, float f) {
        GL11.glScalef((float)this.scale, (float)this.scale, (float)this.scale);
    }

    public void func_82418_a(EntityGuardianAngel par1EntityGuardianAngel, double par2, double par4, double par6, float par8, float par9) {
        BossStatus.setBossStatus((IBossDisplayData)par1EntityGuardianAngel, (boolean)true);
        int i = ((ModelAngelWarrior)this.mainModel).func_82903_a();
        if (i != this.field_82419_a) {
            this.field_82419_a = i;
            this.mainModel = new ModelAngelWarrior();
        }
        super.doRender((EntityLiving)par1EntityGuardianAngel, par2, par4, par6, par8, par9);
    }

    protected void preRenderCallback(EntityLiving entityliving, float f) {
        this.preRenderScale((EntityGuardianAngel)entityliving, f);
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.func_82418_a((EntityGuardianAngel)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.func_82418_a((EntityGuardianAngel)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.func_82418_a((EntityGuardianAngel)par1Entity, par2, par4, par6, par8, par9);
    }

    static {
        nixTextures = new ResourceLocation("etherlegacy:textures/entity/boss/angelguardian.png");
    }
}

