package me.darkphantom1337.anrealmod.Files;

import org.bukkit.configuration.file.FileConfiguration;

import me.darkphantom1337.anrealmod.AnrealMod;

public class FileManager {
	
	private static AnrealMod plugin;
	public static DataFile df;

	@SuppressWarnings("static-access")
	public FileManager(AnrealMod plugin) {
		this.plugin = plugin;
	}
	
	public static void setupAllFiles() {
		df = new DataFile(plugin);
		df.setupDataFile();
	}
	
	public FileConfiguration datafile() {
		return df.getDataFile();
	}
	

	
}
