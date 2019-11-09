package me.darkphantom1337.darkmod.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import me.darkphantom1337.darkmod.DarkMod;

public class BlockBreakListener implements Listener {

	private DarkMod plugin;

	public BlockBreakListener(DarkMod plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onBreakBlock(BlockBreakEvent e) {

	}

}
