package com.christofmeg.justenoughbreeding.utils;

import com.christofmeg.justenoughbreeding.recipe.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.Nullable;

public class Utils {

    public static @Nullable CompoundTag getEntityNbt(Recipe<?> recipe, boolean input) {
        if (recipe instanceof TransformationRecipe transformationRecipe) {
            return input ? transformationRecipe.inputEntityNbt() : transformationRecipe.outputEntityNbt();
        }
        if (input) {
            if (recipe instanceof AllayDuplicationRecipe allayDuplicationRecipe) {
                return allayDuplicationRecipe.inputEntityNbt();
            }
            if (recipe instanceof BreedingRecipe breedingRecipe) {
                return breedingRecipe.inputEntityNbt();
            }
            if (recipe instanceof TamingRecipe tamingRecipe) {
                return tamingRecipe.inputEntityNbt();
            }
            if (recipe instanceof TemperRecipe temperRecipe) {
                return temperRecipe.inputEntityNbt();
            }
            if (recipe instanceof TrustingRecipe trustingRecipe) {
                return trustingRecipe.inputEntityNbt();
            }
        }
        return null;
    }

    public static LivingEntity getLivingEntity(LivingEntity currentLivingEntity, boolean input, Recipe<?> recipe) {
        return currentLivingEntity;
    }

}
