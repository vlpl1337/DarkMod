package me.darkphantom1337.darkmod;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.darkmod.events.BlockBreakListener;
import me.darkphantom1337.darkmod.events.BlockPlaceListener;
import me.darkphantom1337.darkmod.events.InteractListener;
import me.darkphantom1337.darkmod.events.JoinListener;
import me.darkphantom1337.darkmod.files.FileManager;
import me.darkphantom1337.darkmod.gui.GeneratorGUI;

public class DarkMod extends JavaPlugin {

	public FileManager filemgr;

	public void onEnable() {
		getLogger().info("Plugin enabled!");
		filemgr = new FileManager(this);
		filemgr.setupAllFiles();
		Bukkit.getPluginManager().registerEvents(new BlockBreakListener(this), this);
		Bukkit.getPluginManager().registerEvents(new BlockPlaceListener(this), this);
		Bukkit.getPluginManager().registerEvents(new InteractListener(this), this);
		Bukkit.getPluginManager().registerEvents(new JoinListener(this), this);
		Bukkit.getPluginManager().registerEvents(new GeneratorGUI(this), this);

	}

	public void onDisable() {
		getLogger().info("Plugin disabled!");
	}

	public void onLoad() {

	}

}
