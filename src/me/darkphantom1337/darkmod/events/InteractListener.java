package me.darkphantom1337.darkmod.events;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import me.darkphantom1337.darkmod.DarkMod;
import me.darkphantom1337.darkmod.files.FileManager;
import me.darkphantom1337.darkmod.gui.GeneratorGUI;
import me.darkphantom1337.darkmod.machines.Generator;
import nl.insomnia247.deltacxx.nomushroomnote.NoMushroomNoteApi;

public class InteractListener implements Listener {

	private DarkMod plugin;

	public InteractListener(DarkMod plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onClick(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		Location pl = p.getLocation();
		ItemStack item = e.getItem();
		if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
			BlockFace bf = e.getBlockFace(), pf = get(p);
			Block b = e.getClickedBlock();
			Location nl = b.getLocation(), sl = b.getLocation();
			if (NoMushroomNoteApi.blockEquals(nl.getBlock(),
					"minecraft:note_block[instrument=banjo,note=0,powered=false]") == false) {
				if (item != null && item.getType() == Material.STICK
						&& item.getItemMeta().getCustomModelData() == 13371) {
					nl = correctCord(bf, nl);
					String xyz = nl.getBlockX() + "_" + nl.getBlockY() + "_" + nl.getBlockZ();
					NoMushroomNoteApi.setBlock(pf.getOppositeFace(),
							"minecraft:note_block[instrument=banjo,note=0,powered=false]", nl);
					Generator gen = new Generator(0, xyz);
					GeneratorGUI.openGenMenu(p, gen);
				}
			} else {
				if (p.isSneaking() == true) {
						if (item != null && item.getType() == Material.STICK
								&& item.getItemMeta().getCustomModelData() == 13371) {
							nl = correctCord(bf, nl);
							String xyz = nl.getBlockX() + "_" + nl.getBlockY() + "_" + nl.getBlockZ();
							NoMushroomNoteApi.setBlock(pf.getOppositeFace(),
									"minecraft:note_block[instrument=banjo,note=0,powered=false]", nl);
							Generator gen = new Generator(0, xyz);
							GeneratorGUI.openGenMenu(p, gen);
						}
				} else {
					String xyz = sl.getBlockX() + "_" + sl.getBlockY() + "_" + sl.getBlockZ();
					p.sendMessage(xyz);
					if (FileManager.datafile().isSet("Generators." + xyz)) {
						p.sendMessage("set");
						int buffer = FileManager.datafile().getInt("Generators." + xyz);
						Generator gen = new Generator(buffer, xyz);
						GeneratorGUI.openGenMenu(p, gen);
					} else {
						p.sendMessage("Невозможно по идеи");
					}
				}
			}
		}
	}

	public Location correctCord(BlockFace bf, Location nl) {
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
		return nl;
	}

	public static BlockFace get(Player player) {
		float yaw = player.getLocation().getYaw();
		if (yaw < 0) {
			yaw += 360;
		}
		if (yaw >= 315 || yaw < 45) {
			return BlockFace.SOUTH;
		} else if (yaw < 135) {
			return BlockFace.WEST;
		} else if (yaw < 225) {
			return BlockFace.NORTH;
		} else if (yaw < 315) {
			return BlockFace.EAST;
		}
		return BlockFace.NORTH;
	}

}
