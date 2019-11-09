package me.darkphantom1337.darkmod.events;

import org.bukkit.event.Listener;

import me.darkphantom1337.darkmod.DarkMod;

public class JoinEvent implements Listener {
	
	private static DarkMod plugin;

	@SuppressWarnings("static-access")
	public JoinEvent(DarkMod plugin) {
		this.plugin = plugin;
	}

}
