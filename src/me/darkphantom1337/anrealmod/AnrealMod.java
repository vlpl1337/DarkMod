package me.darkphantom1337.anrealmod;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.anrealmod.Files.FileManager;
import me.darkphantom1337.anrealmod.Subjects.Generator;

public class AnrealMod extends JavaPlugin implements Listener {

	public FileManager filemgr;

	public void onEnable() {
		getLogger().info("Plugin enabled!");
		filemgr = new FileManager(this);
		filemgr.setupAllFiles();
		Bukkit.getPluginManager().registerEvents(this, this);
	}

	public void onDisable() {
		getLogger().info("Plugin disabled!");
	}

	public void onLoad() {

	}

	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		Generator gen = new Generator("Генератор", 0, "-554;848;82", "fash8g7s4sd4");
		e.getPlayer().getInventory().addItem(gen.getItemStack());
	}

	@EventHandler
	public void onClick(PlayerInteractEvent e) {
		if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
			Block b = e.getClickedBlock();
			BlockFace bf = e.getBlockFace();
			getLogger().info("" + bf);
			Location nl = b.getLocation();
			if (bf == BlockFace.UP)
				nl.setY(nl.getY() + 1);
			if (bf == BlockFace.NORTH)
				nl.setZ(nl.getZ() - 1);
			if (bf == BlockFace.WEST)
				nl.setX(nl.getX() - 1);
			if (bf == BlockFace.SOUTH)
				nl.setZ(nl.getZ() + 1);
			if (bf == BlockFace.EAST)
				nl.setX(nl.getX() + 1);
			if (bf == BlockFace.DOWN)
				nl.setY(nl.getY() - 1);
			Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
					"setblock " + (int) nl.getX() + " " + (int) nl.getY() + " " + (int) nl.getZ()
							+ " minecraft:mushroom_stem[down=true,east=true,"
							+ "north=true,south=true,up=false,west=true]");
		}
	}

	@EventHandler
	public void onbreak(BlockBreakEvent e) {
		getLogger().info(e.getBlock().getType().toString());
		getLogger().info("" + e.getBlock().getData());
		getLogger().info(e.getBlock().getState().getBlockData().toString());

	}

}
