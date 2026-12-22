package de.example.simplespawn;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimpleSpawn extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("SimpleSpawn enabled.");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (command.getName().equalsIgnoreCase("setspawn")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("This command can only be used by a player.");
                return true;
            }

            if (!player.hasPermission("spawn.set")) {
                player.sendMessage("You don't have permission to use this command.");
                return true;
            }

            Location location = player.getLocation();

            getConfig().set("spawn.world", player.getWorld().getName());
            getConfig().set("spawn.x", location.getX());
            getConfig().set("spawn.y", location.getY());
            getConfig().set("spawn.z", location.getZ());
            getConfig().set("spawn.yaw", location.getYaw());
            getConfig().set("spawn.pitch", location.getPitch());
            saveConfig();

            player.sendMessage("Spawn location has been set.");
            return true;
        }

        if (command.getName().equalsIgnoreCase("spawn")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("This command can only be used by a player.");
                return true;
            }

            if (!getConfig().contains("spawn.world")) {
                player.sendMessage("The spawn location has not been set yet.");
                return true;
            }

            String worldName = getConfig().getString("spawn.world");
            World world = worldName == null ? null : getServer().getWorld(worldName);

            if (world == null) {
                player.sendMessage("The spawn world is not available.");
                return true;
            }

            Location spawn = new Location(
                    world,
                    getConfig().getDouble("spawn.x"),
                    getConfig().getDouble("spawn.y"),
                    getConfig().getDouble("spawn.z"),
                    (float) getConfig().getDouble("spawn.yaw"),
                    (float) getConfig().getDouble("spawn.pitch")
            );

            if (player.teleport(spawn)) {
                player.sendMessage("Teleported to spawn.");
            } else {
                player.sendMessage("Teleportation failed.");
            }
            return true;
        }

        return false;
    }
}
