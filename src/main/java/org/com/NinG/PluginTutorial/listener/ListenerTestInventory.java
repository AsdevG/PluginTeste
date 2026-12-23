package org.com.NinG.PluginTutorial.listener;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.com.NinG.PluginTutorial.apis.Vault;
import org.com.NinG.PluginTutorial.util.TestInventory;

public class ListenerTestInventory extends TestInventory implements Listener {
    public ListenerTestInventory(Vault vault) {
        super(vault);
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof TestInventory)) return;
        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)) return;

        switch (event.getRawSlot()) {
            case 10 -> {
                if (vault.addMoney(player, 10)) {
                    player.sendMessage(Component.text("10$ foram adicionados ao seu saldo", NamedTextColor.GREEN));
                    event.getInventory().setItem(13, balanceItem(player));
                }
            }
            case 16 -> {
                if (vault.withdrawMoney(player, 10)) {
                    player.sendMessage(Component.text("10$ foram removidos do seu saldo", NamedTextColor.RED));
                    event.getInventory().setItem(13, balanceItem(player));
                } else {
                    player.sendMessage(Component.text("Saldo insuficiente!", NamedTextColor.RED));
                }
            }
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (event.getInventory().getHolder() instanceof TestInventory) {
            event.setCancelled(true);
        }
    }
}
