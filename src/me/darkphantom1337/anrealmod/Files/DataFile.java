package me.darkphantom1337.anrealmod.Files;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.anrealmod.AnrealMod;

public class DataFile {

	private static AnrealMod plugin;

	@SuppressWarnings("static-access")
	public DataFile(AnrealMod plugin) {
		this.plugin = plugin;
	}

	public FileConfiguration filecfg;
	public File file;

	public void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getDataFile() {
		return filecfg;
	}

	public void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getDataFile().set("AnrealMod", " File: data.yml || Author: DarkPhantom1337");
		getDataFile().set("List.Coordinates", new ArrayList<String>());

	}

}
