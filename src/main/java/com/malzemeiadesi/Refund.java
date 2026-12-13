package com.malzemeiadesi;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Repairable;

import java.util.Map;

public final class Refund {
    private Refund() {}

    public static void give(ItemStack tool, ServerPlayer player) {
        Config config = Config.get();
        String id = BuiltInRegistries.ITEM.getKey(tool.getItem()).toString();
        Config.Entry override = config.itemOverrides.get(id);

        Item material;
        double amount;
        if (override != null) {
            material = find(override.material);
            amount = override.amount;
        } else {
            amount = amountFor(config, tool);
            material = amount > 0 ? materialOf(config, tool) : null;
        }
        if (material == null || amount <= 0) return;

        int count = (int) amount;
        if (player.getRandom().nextDouble() < amount - count) count++;
        if (count > 0) {
            // Envanter doluysa eşya yere düşer
                       net.minecraft.world.entity.item.ItemEntity drop = new net.minecraft.world.entity.item.ItemEntity(
                    player.level(), player.getX(), player.getY(), player.getZ(), new ItemStack(material, count));
            drop.setNoPickUpDelay();
            player.level().addFreshEntity(drop);
        }
    }

    private static double amountFor(Config config, ItemStack tool) {
        for (Map.Entry<String, Double> e : config.tools.entrySet()) {
            if (!e.getKey().startsWith("#") || e.getValue() == null) continue;
            Identifier tag = Identifier.tryParse(e.getKey().substring(1));
            if (tag != null && tool.is(TagKey.create(Registries.ITEM, tag))) return e.getValue();
        }
        return 0;
    }

    /** Ana malzeme = örste tamirde kullanılan eşya. Mod aletleri de bunu tanımlayabilir. */
    private static Item materialOf(Config config, ItemStack tool) {
        Repairable repairable = tool.get(DataComponents.REPAIRABLE);
        if (repairable == null) return null;
        Item material = repairable.items().stream().findFirst().map(Holder::value).orElse(null);
        if (material == null) return null;
        String replacement = config.materialReplacements.get(BuiltInRegistries.ITEM.getKey(material).toString());
        return replacement == null ? material : find(replacement);
    }

    private static Item find(String id) {
        Identifier key = id == null ? null : Identifier.tryParse(id);
        return key == null ? null : BuiltInRegistries.ITEM.getOptional(key).orElse(null);
    }
}
