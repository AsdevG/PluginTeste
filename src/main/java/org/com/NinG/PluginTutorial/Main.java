package org.com.NinG.PluginTutorial;

import org.com.NinG.PluginTutorial.commands.Test;
import org.com.NinG.PluginTutorial.listener.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;
import org.com.NinG.PluginTutorial.util.TestInventory;
import org.com.NinG.PluginTutorial.apis.Vault;

import java.util.Objects;

public final class Main extends JavaPlugin {


    @Override
    public void onEnable() {
        Vault vault = new Vault(this);

        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        getServer().getPluginManager().registerEvents(new TestInventory(vault), this);

        Test commands = new Test(vault);
        Objects.requireNonNull(getCommand("enderchest"), "enderchest não está no plugin.yml").setExecutor(commands);
        Objects.requireNonNull(getCommand("flamecircle"), "flamecircle não está no plugin.yml").setExecutor(commands);
        Objects.requireNonNull(getCommand("testinv"), "testinv não está no plugin.yml").setExecutor(commands);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

    }
}
