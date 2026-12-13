package io.github.chakyl.splendidslimes.data;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class RavenousFood {
    private final Ingredient food;
    private final int hungerAmount;

    public RavenousFood(ItemStack food, int hungerAmount) {
        this.food = Ingredient.of(food);
        this.hungerAmount = hungerAmount;
    }

    public RavenousFood(TagKey<Item> food, int hungerAmount) {
        this.food = Ingredient.of(food);
        this.hungerAmount = hungerAmount;
    }

    public RavenousFood(Ingredient food, int hungerAmount) {
        this.food = food;
        this.hungerAmount = hungerAmount;
    }

    public Ingredient getFood() {
        return this.food;
    }

    public int getHungerAmount() {
        return this.hungerAmount;
    }
}
