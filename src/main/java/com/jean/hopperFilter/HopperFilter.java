package com.jean.hopperFilter;

import org.bukkit.block.Container;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public final class HopperFilter extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("⚙\uFE0F  Filtro em funis habilitado!");
    }

    // Pega somente o nome do ítem que vai ser filtrado pelo funil (não todas as tags que vem junto)
    String getItemName(String translationKey) {
        if(translationKey == null) return  null;
        String[] names = translationKey.split("\\.");
        return names[names.length-1];
    }

    /* Essa função recebe o nome do funil e do ítem que está passando por ele e compara:
    *  - Se o funil chamar "*" sempre permite a passagem do ítem,
    *  - se o funil começar com *, verifica se o ítem passando termina com o nome do filtro,
    *  - se o funil terminar com *, verifica se o ítem passando começa com o nome do filtro,
    *  - se o filtro começa e termina com *, verifica se o item passando contem o nome do filtro em qualquer posição,
    *  - aceita multiples filtros separados por vírgula.
    * */
    boolean filterMatch(String filterString, String fullItemName){
        String itemName = getItemName(fullItemName).toLowerCase();
        String[] filter = filterString.split(",");
        return Arrays.stream(filter).anyMatch((filter_i) -> {
            if(filter_i.equals("*")){
                return true; // Sempre permite e passagem se o funil chamar apenas '*'
            } else if (filter_i.startsWith("*") && filter_i.endsWith("*")) {
                return itemName.contains(filter_i.substring(1, filter_i.length()-1).toLowerCase());
            } else if(filter_i.endsWith("*")) {
                return itemName.startsWith(filter_i.substring(0, filter_i.length()-1).toLowerCase());
            } else if(filter_i.startsWith("*")) {
                return itemName.endsWith(filter_i.substring(1).toLowerCase());
            } else {
                return filter_i.equalsIgnoreCase(itemName);
            }
        });
    }

    // Quando um ítem tentar ser movido para um funil, chama a verificação dos filtros para cancelar ou não o evento.
    @EventHandler
    void onInventoryMoveItemEvent(InventoryMoveItemEvent event) {
        if (event.getDestination().getType().equals(InventoryType.HOPPER) &&
            event.getDestination().getHolder() instanceof Container) {
            String customName = ((Container) event.getDestination().getHolder()).getCustomName();
            if(customName != null) {
                String itemName = event.getItem().getType().translationKey();
                if(!filterMatch(customName, itemName)) {
                    event.setCancelled(true);
                }
            }
        }
    }

    // Quando um funil tentar pegar um ítem, verifica o filtro e cancela ou não o evento.
    @EventHandler
    void onInventoryPickupItemEvent(InventoryPickupItemEvent event) {
        if(event.getInventory().getHolder() instanceof Container) {
            String customName = ((Container) event.getInventory().getHolder()).getCustomName();
            if (customName != null){
                String itemName = event.getItem().getItemStack().getType().translationKey();
                if(!filterMatch(customName, itemName)) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
