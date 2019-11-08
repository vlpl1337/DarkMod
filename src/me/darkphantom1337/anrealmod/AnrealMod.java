package me.darkphantom1337.anrealmod;

import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.anrealmod.Files.FileManager;

public class AnrealMod extends JavaPlugin {

	public FileManager filemgr;

	public void onEnable() {
		getLogger().info("Plugin enabled!");
		filemgr = new FileManager(this);
		filemgr.setupAllFiles();
	}

	public void onDisable() {
		getLogger().info("Plugin disabled!");
	}

	public void onLoad() {

	}

}
