package org.com.NinG.PluginTutorial.apis;

import net.milkbowl.vault2.chat.Chat;
import net.milkbowl.vault2.economy.Economy;
import net.milkbowl.vault2.permission.Permission;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.com.NinG.PluginTutorial.Main;

import java.math.BigDecimal;

public final class Vault {
    private Economy economy = null;
    private Chat chat = null;
    private Permission perms = null;
    private final Main main;


    public Vault (Main main) {
        this.main = main;
    }

    private <T> T load(Class<T> type) {
        RegisteredServiceProvider<T> provider = main.getServer().getServicesManager().getRegistration(type);
        return provider == null ? null : provider.getProvider();

    }

    public boolean setupEconomy() {
        if(this.main.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        economy = load(Economy.class);
        return economy != null;
    }

    public boolean setupChat() {
        chat = load(Chat.class);
        return chat != null;
    }

    public boolean setupPermissions() {
        perms = load(Permission.class);
        return perms != null;
    }

    public Economy getEconomy() {return economy;}
    public Chat getChat() {return chat;}
    public Permission getPerms() {return perms;}

    public BigDecimal balance(Player player) {
        return economy.balance(main.getName(), player.getUniqueId());
    }
    public String formattedBalance(Player player) {
        return economy.format(main.getName(),balance(player));
    }

    public boolean addMoney(Player player, BigDecimal amount) {
        if (amount.signum() <= 0) return false;
        return economy.deposit(main.getName(), player.getUniqueId(), amount).transactionSuccess();
    }

    public boolean withdrawMoney(Player player, BigDecimal amount) {
        if (amount.signum() <= 0) return false;
        return economy.withdraw(main.getName(), player.getUniqueId(), amount).transactionSuccess();
    }
}
