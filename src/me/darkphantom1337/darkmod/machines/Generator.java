package me.darkphantom1337.darkmod.machines;

import java.util.Arrays;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.darkmod.files.FileManager;

public class Generator {

	/*
	 * Name: Генератор 
	 * ID: 1337:1 
	 * Buffer: 4000 
	 * Dj Out: 25 Dj/s 
	 * Generate: 25 Dj/s
	 * Custom Model Data: 13371 
	 * --->>>  by DarkPhantom1337
	 */

	private FileManager fm;

	private static String name, xyz, key, id = "1337:1";
	private static int buffer, maxbuffer = 4000, maxout = 25, maxgen = 25, cmd = 13371;

	@SuppressWarnings("static-access")
	public Generator(String name, int buffer, String xyz, String key) {
		name = this.name;
		buffer = this.buffer;
		xyz = this.xyz;
		key = this.key;
		updateInfo();
	}

	@SuppressWarnings("static-access")
	public void setName(String name) {
		name = this.name;
		updateInfo();
	}

	public String getName() {
		return name;
	}

	@SuppressWarnings("static-access")
	public void setBuffer(int buffer) {
		buffer = this.buffer;
		updateInfo();
	}

	public int getBuffer() {
		return buffer;
	}

	@SuppressWarnings("static-access")
	public void setXYZ(String xyz) {
		xyz = this.xyz;
		updateInfo();
	}

	public String getXYZ() {
		return xyz;
	}

	public String getKey() {
		return key;
	}

	public String getId() {
		return id;
	}

	public int getMaxBuffer() {
		return maxbuffer;
	}

	public int getMaxOut() {
		return maxout;
	}

	public int getCustomModelData() {
		return cmd;
	}

	public static ItemStack getItemStack() {
		ItemStack genstack = new ItemStack(Material.STICK, 1);
		ItemMeta genmeta = genstack.getItemMeta();
		genmeta.setDisplayName(ChatColor.YELLOW + name);
		genmeta.setLore(Arrays
				.asList(new String[] { "", "§7ID: §6" + id, "§7CMD: §6" + cmd, "§7Макс. буфер: §2" + maxbuffer + "Dj",
						"§7Генерирует: §2" + maxgen + " §7Dj/s", "§7Макс.выход: §с" + maxout + " §7Dj/s", "" }));
		genmeta.setCustomModelData(13371);
		genstack.setItemMeta(genmeta);
		return genstack;
	}

	@SuppressWarnings("static-access")
	private void updateInfo() {
		fm.datafile().set("Generators." + xyz, name + ";" + buffer + ";" + xyz);
	}

}