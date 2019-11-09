package me.darkphantom1337.darkmod.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import me.darkphantom1337.darkmod.DarkMod;
import me.darkphantom1337.darkmod.machines.Generator;

public class JoinListener implements Listener {

	private DarkMod plugin;

	public JoinListener(DarkMod plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onJoinPlayer(PlayerJoinEvent e) {
		e.getPlayer().getInventory().addItem(Generator.getItemStack());
	}

}
