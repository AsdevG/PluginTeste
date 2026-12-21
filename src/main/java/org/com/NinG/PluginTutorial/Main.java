package org.com.NinG.PluginTutorial;

import org.com.NinG.PluginTutorial.commands.Test;
import org.com.NinG.PluginTutorial.listener.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.com.NinG.PluginTutorial.util.TestInventory;
import org.com.NinG.PluginTutorial.apis.Vault;

import java.util.Objects;

public final class Main extends JavaPlugin {


    @Override
    public void onEnable() {
        Vault vault = new Vault(this);
        vault.setupEconomy();
        vault.setupPermissions();
        /*
        if (!vault.setupEconomy()) {
            getLogger().severe("Nenhum sistema de economia encontrado, desativando o plugin!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        if (!vault.setupPermissions()) {
            getLogger().warning("Sem plugin de permissões, recursos de permissão desabilitados!");
        }
         */

        getServer().getPluginManager().registerEvents(new Player(), this);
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
