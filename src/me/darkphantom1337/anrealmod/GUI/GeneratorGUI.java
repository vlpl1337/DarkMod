package me.darkphantom1337.anrealmod.GUI;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GeneratorGUI {

	public Inventory genmenu = Bukkit.createInventory(null, 36, "Генератор");
	
	public void openGenMenu(Player p) {
		ItemStack process = new ItemStack(Material.MAP,1);
		ItemMeta prometa = process.getItemMeta();
		prometa.setDisplayName("");
		prometa.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
		prometa.addItemFlags(ItemFlag.HIDE_DESTROYS);
		prometa.setCustomModelData(1237);
		process.setItemMeta(prometa);
	    genmenu.setItem(0, );
	}

}
