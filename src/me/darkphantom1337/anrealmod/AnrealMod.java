package me.darkphantom1337.anrealmod;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class AnrealMod extends JavaPlugin implements Listener{
	
	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(this, this);

	}
	
	public void onDisable() {
		
	}
	
	public void onLoad() {
		
	}
	
	@EventHandler
	public void onJoinPlayer(PlayerJoinEvent e){
		e.getPlayer().getInventory().addItem(getBlockNeft());
	}
	
	public static ItemStack getBlockNeft() {
		   ItemStack neft = new ItemStack(Material.DIAMOND_SWORD,1);
		   ItemMeta neft_meta = neft.getItemMeta();
		   neft_meta.setDisplayName("&eֽופעü ?");
		   neft_meta.setCustomModelData(1234567);
		   neft.setItemMeta(neft_meta);
		   return neft;
	}
	

		
}
