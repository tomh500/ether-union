package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.gen.MapGenBase;

public class MapEtherCave
extends MapGenBase {
    protected void generateLargeCaveNode(long par1, int par3, int par4, byte[] par5ArrayOfByte, double par6, double par8, double par10) {
        this.generateCaveNode(par1, par3, par4, par5ArrayOfByte, par6, par8, par10, 1.0f + this.rand.nextFloat() * 6.0f, 0.0f, 0.0f, -1, -1, 0.5);
    }

    protected void generateCaveNode(long par1, int par3, int par4, byte[] par5ArrayOfByte, double par6, double par8, double par10, float par12, float par13, float par14, int par15, int par16, double par17) {
        boolean var28;
        double var19 = par3 * 16 + 8;
        double var21 = par4 * 16 + 8;
        float var23 = 0.0f;
        float var24 = 0.0f;
        Random var25 = new Random(par1);
        if (par16 <= 0) {
            int var26 = this.range * 16 - 16;
            par16 = var26 - var25.nextInt(var26 / 4);
        }
        boolean var54 = false;
        if (par15 == -1) {
            par15 = par16 / 2;
            var54 = true;
        }
        int var27 = var25.nextInt(par16 / 2) + par16 / 4;
        boolean bl = var28 = var25.nextInt(6) == 0;
        while (par15 < par16) {
            double var29 = 1.5 + (double)(MathHelper.cos((float)((float)par15 * 3.141593f / (float)par16)) * par12 * 1.0f);
            double var31 = var29 * par17;
            float var33 = MathHelper.sin((float)par14);
            float var34 = MathHelper.cos((float)par14);
            par6 += (double)(MathHelper.sin((float)par13) * var33);
            par8 += (double)var34;
            par10 += (double)(MathHelper.cos((float)par13) * var33);
            par14 = var28 ? (par14 *= 0.92f) : (par14 *= 0.7f);
            par14 += var24 * 0.1f;
            par13 += var23 * 0.1f;
            var24 *= 0.9f;
            var23 *= 0.75f;
            var24 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 2.0f;
            var23 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 4.0f;
            if (!var54 && par15 == var27 && par12 > 1.0f && par16 > 0) {
                this.generateCaveNode(var25.nextLong(), par3, par4, par5ArrayOfByte, par6, par8, par10, var25.nextFloat() * 0.5f + 0.5f, par13 - 1.570796f, par14 / 3.0f, par15, par16, 1.0);
                this.generateCaveNode(var25.nextLong(), par3, par4, par5ArrayOfByte, par6, par8, par10, var25.nextFloat() * 0.5f + 0.5f, par13 + 1.570796f, par14 / 3.0f, par15, par16, 1.0);
                return;
            }
            if (var54 || var25.nextInt(4) != 0) {
                double var35 = par6 - var19;
                double var37 = par10 - var21;
                double var39 = par16 - par15;
                double var41 = par12 + 2.0f + 16.0f;
                if (var35 * var35 + var37 * var37 - var39 * var39 > var41 * var41) {
                    return;
                }
                if (par6 >= var19 - 16.0 - var29 * 2.0 && par10 >= var21 - 16.0 - var29 * 2.0 && par6 <= var19 + 16.0 + var29 * 2.0 && par10 <= var21 + 16.0 + var29 * 2.0) {
                    int var48;
                    double var46;
                    int var45;
                    double var59;
                    int var55 = MathHelper.floor_double((double)(par6 - var29)) - par3 * 16 - 1;
                    int var36 = MathHelper.floor_double((double)(par6 + var29)) - par3 * 16 + 1;
                    int var57 = MathHelper.floor_double((double)(par8 - var31)) - 1;
                    int var38 = MathHelper.floor_double((double)(par8 + var31)) + 1;
                    int var56 = MathHelper.floor_double((double)(par10 - var29)) - par4 * 16 - 1;
                    int var40 = MathHelper.floor_double((double)(par10 + var29)) - par4 * 16 + 1;
                    if (var55 < 0) {
                        var55 = 0;
                    }
                    if (var36 > 16) {
                        var36 = 16;
                    }
                    if (var57 < 1) {
                        var57 = 1;
                    }
                    if (var38 > 120) {
                        var38 = 120;
                    }
                    if (var56 < 0) {
                        var56 = 0;
                    }
                    if (var40 > 16) {
                        var40 = 16;
                    }
                    boolean var58 = false;
                    for (int var42 = var55; !var58 && var42 < var36; ++var42) {
                        for (int var43 = var56; !var58 && var43 < var40; ++var43) {
                            for (int var44 = var38 + 1; !var58 && var44 >= var57 - 1; --var44) {
                                int var452 = (var42 * 16 + var43) * 128 + var44;
                                if (var44 < 0 || var44 >= 128) continue;
                                if (par5ArrayOfByte[var452] == Legacy.id(mod_olympian.DarkDirt) || par5ArrayOfByte[var452] == Legacy.id(mod_olympian.HolyStone)) {
                                    var58 = true;
                                }
                                if (var44 == var57 - 1 || var42 == var55 || var42 == var36 - 1 || var43 == var56 || var43 == var40 - 1) continue;
                                var44 = var57;
                            }
                        }
                    }
                    for (var41 = (double)var55; var41 < (double)var36; var41 += 1.0) {
                        var59 = (var41 + (double)(par3 * 16) + 0.5 - par6) / var29;
                        for (var45 = var56; var45 < var40; ++var45) {
                            var46 = ((double)(var45 + par4 * 16) + 0.5 - par10) / var29;
                            var48 = (int)((var41 * 16.0 + (double)var45) * 128.0 + (double)var38);
                            if (!(var59 * var59 + var46 * var46 < 1.0)) continue;
                            for (int var50 = var38 - 1; var50 >= var57; --var50) {
                                byte var53;
                                double var51 = ((double)var50 + 0.5 - par8) / var31;
                                if (var51 > -1.6 && var59 * var59 + var51 * var51 + var46 * var46 < 1.9 && ((var53 = par5ArrayOfByte[var48]) == Legacy.id(mod_olympian.HolyStone) || var53 == Legacy.id(mod_olympian.OlympianGrass) || var53 == Legacy.id(mod_olympian.DarkDirt) || var53 == Legacy.id(mod_olympian.DarkDirt))) {
                                    par5ArrayOfByte[var48] = (byte)Legacy.id(mod_olympian.HolyStone);
                                }
                                --var48;
                            }
                        }
                    }
                    if (!var58) {
                        for (var41 = (double)var55; var41 < (double)var36; var41 += 1.0) {
                            var59 = (var41 + (double)(par3 * 16) + 0.5 - par6) / var29;
                            for (var45 = var56; var45 < var40; ++var45) {
                                var46 = ((double)(var45 + par4 * 16) + 0.5 - par10) / var29;
                                var48 = (int)((var41 * 16.0 + (double)var45) * 128.0 + (double)var38);
                                boolean var49 = false;
                                if (!(var59 * var59 + var46 * var46 < 1.0)) continue;
                                for (int var50 = var38 - 1; var50 >= var57; --var50) {
                                    double var51 = ((double)var50 + 0.5 - par8) / var31;
                                    if (var51 > -0.7 && var59 * var59 + var51 * var51 + var46 * var46 < 1.0) {
                                        byte var53 = par5ArrayOfByte[var48];
                                        if (var53 == Legacy.id(mod_olympian.OlympianGrass)) {
                                            var49 = true;
                                        }
                                        if (var53 == Legacy.id(mod_olympian.HolyStone) || var53 == Legacy.id(mod_olympian.DarkDirt) || var53 == Legacy.id(mod_olympian.HolyStone) || var53 == Legacy.id(mod_olympian.HolyStone) || var53 == Legacy.id(mod_olympian.DarkDirt) || var53 == Legacy.id(mod_olympian.OlympianGrass)) {
                                            if (var50 < 10) {
                                                par5ArrayOfByte[var48] = this.rand.nextBoolean() ? (byte)Legacy.id(mod_olympian.OlympianGrass) : (byte)Legacy.id(mod_olympian.DarkDirt);
                                            } else {
                                                par5ArrayOfByte[var48] = 0;
                                                if (var49 && par5ArrayOfByte[var48 - 1] == Legacy.id(mod_olympian.OlympianGrass)) {
                                                    par5ArrayOfByte[var48 - 1] = (byte)this.rand.nextInt(var45 + par4 * 16);
                                                }
                                            }
                                        }
                                    }
                                    --var48;
                                }
                            }
                        }
                        if (var54) break;
                    }
                }
            }
            ++par15;
        }
    }

    protected void recursiveGenerate(World par1World, int par2, int par3, int par4, int par5, byte[] par6ArrayOfByte) {
        int var7 = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(40) + 1) + 1);
        if (this.rand.nextInt(15) != 0) {
            var7 = 0;
        }
        for (int var8 = 0; var8 < var7; ++var8) {
            double var9 = par2 * 16 + this.rand.nextInt(16);
            double var11 = this.rand.nextInt(this.rand.nextInt(120) + 8);
            double var13 = par3 * 16 + this.rand.nextInt(16);
            int var15 = 1;
            if (this.rand.nextInt(4) == 0) {
                this.generateLargeCaveNode(this.rand.nextLong(), par4, par5, par6ArrayOfByte, var9, var11, var13);
                var15 += this.rand.nextInt(4);
            }
            for (int var16 = 0; var16 < var15; ++var16) {
                float var17 = this.rand.nextFloat() * 3.141593f * 2.0f;
                float var18 = (this.rand.nextFloat() - 0.5f) * 2.0f / 8.0f;
                float var19 = this.rand.nextFloat() * 2.0f + this.rand.nextFloat();
                if (this.rand.nextInt(10) == 0) {
                    var19 *= this.rand.nextFloat() * this.rand.nextFloat() * 3.0f + 1.0f;
                }
                this.generateCaveNode(this.rand.nextLong(), par4, par5, par6ArrayOfByte, var9, var11, var13, var19, var17, var18, 0, 0, 1.0);
            }
        }
    }
}

