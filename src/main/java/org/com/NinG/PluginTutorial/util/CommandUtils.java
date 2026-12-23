package org.com.NinG.PluginTutorial.util;



import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public class CommandUtils {
    private final JavaPlugin javaPlugin;

    public CommandUtils(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    public void registerCommand(String command, CommandExecutor executor) {
        Objects.requireNonNull(javaPlugin.getCommand(command), (command +" não está no plugin.yml")).setExecutor(executor);
    }
}
