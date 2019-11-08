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

	public void setupAllFiles() {
		df = new DataFile(plugin);
		df.setupDataFile();
		if (!datafile().isSet("AnrealMod")) {
			df.firstFill();
		}
	}

	public FileConfiguration datafile() {
		return df.getDataFile();
	}

}
