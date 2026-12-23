package org.com.NinG.PluginTutorial;

import org.com.NinG.PluginTutorial.commands.EnderChest;
import org.com.NinG.PluginTutorial.commands.FlameCircle;
import org.com.NinG.PluginTutorial.commands.TestInv;
import org.bukkit.plugin.java.JavaPlugin;
import org.com.NinG.PluginTutorial.listener.ListenerTestInventory;
import org.com.NinG.PluginTutorial.apis.Vault;
import org.com.NinG.PluginTutorial.util.CommandUtils;

public final class Main extends JavaPlugin {


    @Override
    public void onEnable() {
        CommandUtils commandUtils = new CommandUtils(this);
        Vault vault = new Vault(this);

        getServer().getPluginManager().registerEvents(new ListenerTestInventory(vault), this);
        commandUtils.registerCommand("enderchest", new EnderChest());
        commandUtils.registerCommand("flameCircle", new FlameCircle());
        commandUtils.registerCommand("testinv", new TestInv(vault));

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

    }
}
