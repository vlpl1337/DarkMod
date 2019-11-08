package me.darkphantom1337.anrealmod.Subjects;

import java.util.Arrays;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.anrealmod.Files.FileManager;

public class Generator {

	private FileManager fm;

	private String name, xyz, key, id = "1337:1";
	private int buffer, maxbuffer = 4000, maxout = 25, cmd = 13371;

	public Generator(String name, int buffer, String xyz, String key) {
		name = this.name;
		buffer = this.buffer;
		xyz = this.xyz;
		key = this.key;
		updateInfo();
	}

	public void setName(String name) {
		name = this.name;
		updateInfo();
	}

	public String getName() {
		return name;
	}

	public void setBuffer(int buffer) {
		buffer = this.buffer;
		updateInfo();
	}

	public int getBuffer() {
		return buffer;
	}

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

    public ItemStack getItemStack() {
		ItemStack genstack = new ItemStack(Material.IRON_BLOCK, 1);
		ItemMeta genmeta = genstack.getItemMeta();
		genmeta.setDisplayName(ChatColor.YELLOW + name);
		genmeta.setLore(Arrays.asList(new String[] { "", "§7ID: §6" + id, "§7CMD: §6" + cmd,
				"§7Макс. буфер: §2" + maxbuffer + "Dj", "Макс.выход: §8" + maxout + " Dj/s" }));
		genmeta.setCustomModelData(13371);
		genmeta.addItemFlags(ItemFlag.HIDE_PLACED_ON);
		genmeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
		genmeta.addItemFlags(ItemFlag.HIDE_DESTROYS);
		genmeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
		genstack.setItemMeta(genmeta);
		return genstack;
	}

	private void updateInfo() {
		fm.datafile().set("Generators." + xyz, name + ";" + buffer + ";" + xyz);
	}

}