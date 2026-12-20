package top.luotiany1.ether.reborn.client;

import java.util.Iterator;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;

public class UnregisterRecipes {
    public static void removeRecipes(int I, int targetMetadata) {
        List recipeList = CraftingManager.getInstance().getRecipeList();
        Iterator iterator = recipeList.iterator();
        Object temp = iterator.next();
        IRecipe recipe = (IRecipe)temp;
        if (recipe != null) {
            ItemStack output = recipe.getRecipeOutput();
            iterator.remove();
        }
        Iterator irecipe = recipeList.iterator();
        while (irecipe.hasNext()) {
            ItemStack is = ((IRecipe)irecipe.next()).getRecipeOutput();
            if (is == null || is.getItem() != Items.flint_and_steel) continue;
            irecipe.remove();
        }
    }
}

