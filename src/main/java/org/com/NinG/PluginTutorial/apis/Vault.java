package org.com.NinG.PluginTutorial.apis;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.com.NinG.PluginTutorial.Main;


public final class Vault {
    private Economy economy = null;
    private final Main main;


    public Vault (Main main) {
        this.main = main;
    }

    public Economy getEconomy() {
        if(economy == null) {
            RegisteredServiceProvider<Economy> rsp = main.getServer().getServicesManager().getRegistration(Economy.class);
            if (rsp != null) economy = rsp.getProvider();
        }
        return economy;
    }

    public double balance(Player player) {
        return getEconomy().getBalance(player);
    }
    public String formattedBalance(Player player) {
        return getEconomy().format(balance(player));
    }

    public boolean addMoney(Player player, double amount) {
        if (amount <= 0) return false;
        return getEconomy().depositPlayer(player, amount).transactionSuccess();
    }

    public boolean withdrawMoney(Player player, double amount) {
        if (amount <= 0) return false;
        return getEconomy().withdrawPlayer(player,amount).transactionSuccess();
    }
}
