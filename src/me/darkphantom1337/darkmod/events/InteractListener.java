package me.darkphantom1337.darkmod.events;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

import me.darkphantom1337.darkmod.DarkMod;
import me.darkphantom1337.darkmod.machines.Generator;

public class InteractListener implements Listener {

	private DarkMod plugin;

	public InteractListener(DarkMod plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("deprecation")
	@EventHandler
	public void onClick(PlayerInteractEvent e) {
		if (e.getPlayer().getItemInHand() != null) {
			if (e.getPlayer().getItemInHand().getType() == Material.STICK) {
				if (e.getPlayer().getItemInHand().getItemMeta().getCustomModelData() == 13371) {
					if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
						Block b = e.getClickedBlock();
						BlockFace bf = e.getBlockFace();
						plugin.getLogger().info("" + bf);
						Location nl = b.getLocation();
						if (bf == BlockFace.UP)
							nl.setY(nl.getY() + 1);
						if (bf == BlockFace.NORTH)
							nl.setZ(nl.getZ() - 1);
						if (bf == BlockFace.WEST)
							nl.setX(nl.getX() - 1);
						if (bf == BlockFace.SOUTH)
							nl.setZ(nl.getZ() + 1);
						if (bf == BlockFace.EAST)
							nl.setX(nl.getX() + 1);
						if (bf == BlockFace.DOWN)
							nl.setY(nl.getY() - 1);
						String xyz = "" + nl.getX() + ";" + nl.getY() + ";" + nl.getZ();
						Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
								"setblock " + (int) nl.getX() + " " + (int) nl.getY() + " " + (int) nl.getZ()
										+ " minecraft:brown_mushroom_block[down=false,east=false,north=false,"
										+ "south=false,up=false,west=true] replace");
						Generator gn = new Generator(0,xyz,"fdoefjw7");
					}
				}
			}
		}
	}

}
