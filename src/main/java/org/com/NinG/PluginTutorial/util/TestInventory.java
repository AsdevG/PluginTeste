package org.com.NinG.PluginTutorial.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import org.com.NinG.PluginTutorial.apis.Vault;

import java.util.List;

public class TestInventory implements InventoryHolder {
    protected final Vault vault;
    protected Inventory inventory;

    public TestInventory(Vault vault) {
        this.vault = vault;
    }

    public void open(Player player) {
        inventory = Bukkit.createInventory(this, 27, Component.text("Inventário teste" , NamedTextColor.GOLD));
        inventory.setItem(10, add10Item());
        inventory.setItem(13, balanceItem(player));
        inventory.setItem(16, remove10Item());
        player.openInventory(inventory);
    }

    protected ItemStack balanceItem(Player player) {
        return item(Material.REDSTONE,
                text("Poupança", NamedTextColor.GREEN),
                List.of(
                        text("Saldo: ", NamedTextColor.GREEN)
                                .append(text(vault.formattedBalance(player), NamedTextColor.WHITE)),
                        text("Player: ", NamedTextColor.GREEN)
                                .append(text(player.getName(), NamedTextColor.RED))));
    }

    private ItemStack add10Item() {
        return item(Material.GREEN_WOOL,
                text("Add 10", NamedTextColor.GREEN),
                List.of(text("Adiciona 10$ ao seu saldo", NamedTextColor.GOLD)));
    }

    private ItemStack remove10Item() {
        return item(Material.RED_WOOL,
                text("Remove 10", NamedTextColor.RED),
                List.of(text("Remove 10$ do seu saldo", NamedTextColor.GOLD)));
    }

    private ItemStack item(Material material, Component name, List<Component> lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(name);
        meta.lore(lore);
        item.setItemMeta(meta);
        return item;
    }

    private Component text(String content, NamedTextColor color) {
        return Component.text(content, color).decoration(TextDecoration.ITALIC, false);
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }
}
