package me.darkphantom1337.anrealmod;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class AnrealMod extends JavaPlugin{
	
	public void onEnable() {
		getLogger().info("Plugin enabled!");
	}
	
	public void onDisable() {
		getLogger().info("Plugin disabled!");
	}
	
	public void onLoad() {
		
	}
	
}
