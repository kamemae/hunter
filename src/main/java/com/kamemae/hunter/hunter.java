package com.kamemae.hunter;

import org.bukkit.plugin.java.JavaPlugin;
import com.kamemae.hunter.managers.PluginManager;
import com.kamemae.hunter.listeners.PlayerListener;

public class hunter extends JavaPlugin {
    
    @Override
    public void onEnable() {
        
        // Initialize managers
        PluginManager.getInstance().initialize();
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        
        getLogger().info(getDescription().getName() + " has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info(getDescription().getName() + " has been disabled!");
    }
    
}