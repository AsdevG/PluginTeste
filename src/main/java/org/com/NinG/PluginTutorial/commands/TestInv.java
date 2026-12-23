package org.com.NinG.PluginTutorial.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.com.NinG.PluginTutorial.apis.Vault;
import org.com.NinG.PluginTutorial.util.TestInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class TestInv implements CommandExecutor, TabCompleter {
    private final Vault vault;
    private final TestInventory testInventory;

    public TestInv(Vault vault) {
        this.vault = vault;
        this.testInventory = new TestInventory(vault);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Apénas players podem usar este commando!!", NamedTextColor.RED));
            return true;

        } else if (command.getName().equalsIgnoreCase("testinv")) {
            if (vault.getEconomy() == null) {
                player.sendMessage(Component.text("Economia indisponível no momento!", NamedTextColor.RED));
                return true;
            }
            testInventory.open(player);
            return true;
        }
        return false;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        return List.of();
    }
}
