package me.darkphantom1337.darkmod.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import me.darkphantom1337.darkmod.DarkMod;
import me.darkphantom1337.darkmod.machines.Generator;

public class GeneratorGUI implements Listener{

	private DarkMod plugin;

	public GeneratorGUI(DarkMod plugin) {
		this.plugin = plugin;
	}

	public static Inventory genmenu = Bukkit.createInventory(null, 45,
			ChatColor.DARK_GRAY + "                 Генератор");

	public static void openGenMenu(Player p, Generator gen) {
		int LS3[] = { 0, 9, 27, 36 }; // Левые слоты
		int RS3[] = { 8, 17, 35, 44 }; // Правые слоты
		int CS3[] = { 5, 41 }; // Центральные верхние и нижние
		int US3[] = { 13, 14 }; // Центральные
		int OS1[] = { 18, 20, 3, 39, 26 }; // Слева 3 строчка "Модификаторы"
		int BS3[] = { 23, 24, 25 };
		for (int i : LS3)
			genmenu.setItem(i, getCustomStick(13101, " ")); // Установит левую часть инвентаря
		for (int i : RS3)
			genmenu.setItem(i, getCustomStick(13102, " ")); // Установит правую часть инвентаря
		for (int i : CS3)
			genmenu.setItem(i, getCustomStick(13103, " ")); // Установит центр.верх/низ инвентаря
		for (int i : US3)
			genmenu.setItem(i, getCustomStick(13104, " ")); // Установит именно центр инвентаря
		for (int i : OS1)
			genmenu.setItem(i, getCustomStick(13106, " ")); // Установит единичные вокруг модификаторов

		genmenu.setItem(21, getCustomStick(13121, " ")); // Установит иконку горения в центре 20-35 прогресс бар
		getBufferStick(gen);
		p.openInventory(genmenu);
	}

	@EventHandler
	public void onMenuClick(InventoryClickEvent e) {
		if (e.getClickedInventory() != null) {
			int slot = e.getSlot();
			if (slot != 0 && slot != 9 && slot != 27 && slot != 36 && slot != 8 && slot != 17 && slot != 35
					&& slot != 44 && slot != 5 && slot != 41 && slot != 13 && slot != 14 && slot != 18 && slot != 20
					&& slot != 3 && slot != 39 && slot != 26 && slot != 23 && slot != 24 && slot != 25) {
				e.setCursor(new ItemStack(Material.ACACIA_BOAT, 1));
			} else
				e.setCancelled(true);

		}
	}

	public static ItemStack getCustomStick(int cmd, String name) {
		ItemStack stick = new ItemStack(Material.STICK, 1);
		ItemMeta smeta = stick.getItemMeta();
		smeta.setDisplayName(name);
		smeta.setCustomModelData(cmd);
		stick.setItemMeta(smeta);
		return stick;
	}

	public static void getBufferStick(Generator gen) {
		int en = gen.getBuffer();
		if (en == 0) {
			genmenu.setItem(23, getCustomStick(13108, "§4" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13109, "§4" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§4" + en + " §f/ §a4000 §7Dj"));
		}
		if (en > 0 && en < 200) {
			genmenu.setItem(23, getCustomStick(13111, "§c" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13109, "§c" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§c" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 200 && en < 600) {
			genmenu.setItem(23, getCustomStick(13112, "§6" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13109, "§6" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§6" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 600 && en < 1000) {
			genmenu.setItem(23, getCustomStick(13113, "§6" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13109, "§6" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§6" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 1000 && en < 1200) {
			genmenu.setItem(23, getCustomStick(13114, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13109, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§e" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 1200 && en < 1600) {
			genmenu.setItem(23, getCustomStick(13114, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13115, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§e" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 1600 && en < 2000) {
			genmenu.setItem(23, getCustomStick(13114, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13116, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§e" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 2000 && en < 2600) {
			genmenu.setItem(23, getCustomStick(13114, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13117, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13110, "§e" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 2600 && en < 3200) {
			genmenu.setItem(23, getCustomStick(13114, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13117, "§e" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13118, "§e" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 3200 && en < 3600) {
			genmenu.setItem(23, getCustomStick(13114, "§2" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13117, "§2" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13119, "§2" + en + " §f/ §a4000 §7Dj"));
		}
		if (en >= 3600 && en <= 4000) {
			genmenu.setItem(23, getCustomStick(13114, "§a" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(24, getCustomStick(13117, "§a" + en + " §f/ §a4000 §7Dj"));
			genmenu.setItem(25, getCustomStick(13120, "§a" + en + " §f/ §a4000 §7Dj"));
		}
	}
}
