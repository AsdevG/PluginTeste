package org.com.NinG.PluginTutorial.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.*;
import org.com.NinG.PluginTutorial.apis.Vault;
import org.com.NinG.PluginTutorial.util.ParticleVFX;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.com.NinG.PluginTutorial.util.TestInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class Test implements CommandExecutor, TabCompleter {
    private final ParticleVFX particleVFX = new ParticleVFX();
    private final TestInventory testInventory;
    private final Vault vault;

    public Test(Vault vault) {
        this.vault = vault;
        this.testInventory = new TestInventory(vault);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§Apénas players podem utilizar este commando!!");
            return true;
        }

        if (command.getName().equalsIgnoreCase("flamecircle")) {
            Location location = player.getLocation();
            particleVFX.drawCylinder(location, 5, 60, 30, 0.5);
            return true;

        } else if (command.getName().equalsIgnoreCase("enderchest")) {
            player.openInventory(player.getEnderChest());
            return true;

        } else if (command.getName().equalsIgnoreCase("testinv")) {
            if(vault.getEconomy() == null) {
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
