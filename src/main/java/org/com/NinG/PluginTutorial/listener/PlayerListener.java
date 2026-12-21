package org.com.NinG.PluginTutorial.listener;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;

public class PlayerListener implements Listener {

    @EventHandler
    public void testPriority1(PlayerInteractAtEntityEvent event) {
        event.getPlayer().sendMessage("1. Normal");
        event.setCancelled(true);
    }

    @EventHandler (priority = EventPriority.HIGHEST)
    public void testpriority2(PlayerInteractAtEntityEvent event) {
        event.getPlayer().sendMessage("2. Hightest");
    }

    @EventHandler
    public void onClickRightEntity(PlayerInteractAtEntityEvent event) {
        if (event.getRightClicked().getType() == EntityType.COW) {
            event.getRightClicked().getLocation().createExplosion(2.5f);
        }
    }
}
