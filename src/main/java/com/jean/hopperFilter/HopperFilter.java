package com.jean.hopperFilter;

import org.bukkit.block.Container;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.logging.Logger;

public final class HopperFilter extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("⚙\uFE0F  Filtro em funis habilitado!");
    }

    String getItemName(String translationKey) {
        if(translationKey == null) return  null;
        String[] names = translationKey.split("\\.");
        getLogger().info("Nomes filtrados pelo funil: " + Arrays.toString(names));
        return names[names.length-1];
    }

    boolean filterMatch(String filterString, String fullItemName){
        String itemName = getItemName(fullItemName);
        String[] filter = filterString.split(",");
        return Arrays.asList(filter).stream().anyMatch((filter_i) -> {
            if(filter_i.startsWith("*") && filter_i.endsWith("*")){
                return itemName.contains(filter_i.substring(1, filter_i.length()-1));
            } else if(filter_i.endsWith("*")) {
                return itemName.startsWith(filter_i.substring(0, filter_i.length()-1));
            } else if(filter_i.startsWith("*")) {
                return itemName.endsWith(filter_i.substring(1));
            } else {
                return filter_i.equalsIgnoreCase(itemName);
            }
        });
    }

    @EventHandler
    void onInventoryMoveItemEvent(InventoryMoveItemEvent event) {
        if (event.getDestination().getType().equals(InventoryType.HOPPER) &&
            event.getDestination().getHolder() instanceof Container) {
            String customName = String.valueOf(((Container) event.getDestination().getHolder()).customName());
            if(customName != null) {
                String itemName = event.getItem().getType().translationKey();
                if(!filterMatch(customName, itemName)) {
                    event.setCancelled(true);
                    getLogger().info("Cancelou o evento de MOVER o item: " + itemName);
                }
            }
        }
    }

    @EventHandler
    void onInventoryPickupItemEvent(InventoryPickupItemEvent event) {
        if(event.getInventory().getHolder() instanceof Container) {
            String customName = String.valueOf(((Container) event.getInventory().getHolder()).customName());
            if (customName != null){
                String itemName = event.getItem().getItemStack().getType().translationKey();
                if(!filterMatch(customName, itemName)) {
                    event.setCancelled(true);
                    getLogger().info("Cancelou o evento de PEGAR o item: " + itemName);
                }
            }
        }
    }
}
