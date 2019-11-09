package me.darkphantom1337.darkmod.files;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import me.darkphantom1337.darkmod.DarkMod;

public class FileManager {

	private static DarkMod plugin;
	public static DataFile df;

	@SuppressWarnings("static-access")
	public FileManager(DarkMod plugin) {
		this.plugin = plugin;
	}

	public void setupAllFiles() {
		df = new DataFile(plugin);
		df.setupDataFile();
		if (!datafile().isSet("AnrealMod")) {
			df.firstFill();
		}
	}

	public static FileConfiguration datafile() {
		return df.getDataFile();
	}
	
}
