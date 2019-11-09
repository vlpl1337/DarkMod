package me.darkphantom1337.anrealmod.Events;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.anrealmod.AnrealMod;

public class BlockPlace implements Listener {

	private static AnrealMod plugin;

	@SuppressWarnings("static-access")
	public BlockPlace(AnrealMod plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("deprecation")
	@EventHandler
	public void onPlaceBlock(BlockPlaceEvent e) {
		Block b = e.getBlock();
	
		Material mat = b.getType();
		String xyz = b.getX() + ";" + b.getY() + ";" + b.getZ();
		if (mat == Material.IRON_BLOCK) {
			e.setCancelled(true);
			if (e.getItemInHand().getItemMeta().hasCustomModelData()) {
				if (e.getItemInHand().getItemMeta().getCustomModelData() == 13371) {
					int amount = e.getPlayer().getInventory().getItemInHand().getAmount();
					if (amount == 1) {
						e.getPlayer().setItemInHand(new ItemStack(Material.AIR));
						e.getBlock().getLocation().getBlock().setType(Material.Iron);
					}
					else {
						e.getPlayer().setItemInHand(new ItemStack(e.getItemInHand().getType(), amount - 1));
					}
				}
			}
		}
	}

}
