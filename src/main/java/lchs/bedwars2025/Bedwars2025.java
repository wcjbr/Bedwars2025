package lchs.bedwars2025;

import lchs.bedwars2025.listener.PlayerJoin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import java.io.File;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.mvplugins.multiverse.core.MultiverseCore;
import org.mvplugins.multiverse.core.teleportation.AsyncSafetyTeleporter;
import org.mvplugins.multiverse.core.teleportation.AsyncSafetyTeleporterAction;
import org.mvplugins.multiverse.core.world.MultiverseWorld;
import org.mvplugins.multiverse.core.world.options.ImportWorldOptions;
import org.mvplugins.multiverse.external.vavr.control.Option;

import java.util.Objects;
import java.util.logging.Logger;

import static org.bukkit.Bukkit.getPlayerExact;

public final class Bedwars2025 extends JavaPlugin {
    public final Logger logger = getLogger();
    private static Bedwars2025 instance;
    public static MultiverseCore mvCore;

    public static Bedwars2025 getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;
        logger.info("Bedwars2025加载中...");
        logger.info("    ____           __                        ___   ____ ___   ______   _    __         ___ ____ ");
        logger.info("   / __ )___  ____/ /      ______ __________|__ \\ / __ \\__ \\ / ____/  | |  / /__  ____<  // __ \\");
        logger.info("  / __  / _ \\/ __  / | /| / / __ `/ ___/ ___/_/ // / / /_/ //___ \\    | | / / _ \\/ ___/ // / / /");
        logger.info(" / /_/ /  __/ /_/ /| |/ |/ / /_/ / /  (__  ) __// /_/ / __/____/ /    | |/ /  __/ /  / // /_/ / ");
        logger.info("/_____/\\___/\\__,_/ |__/|__/\\__,_/_/  /____/____/\\____/____/_____/     |___/\\___/_/  /_(_)____/  ");
        logger.info("                                                                                                ");
        if (getServer().getPluginManager().isPluginEnabled("Multiverse-Core")) {
            mvCore = (MultiverseCore) getServer().getPluginManager().getPlugin("Multiverse-Core");
            getLogger().info("已成功连接 Multiverse-Core API");
        } else {
            getLogger().warning("Multiverse-Core 未找到，插件被禁用！");
            getServer().getPluginManager().disablePlugin(this);
        }
        PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents(new PlayerJoin(), this);
        Objects.requireNonNull(getCommand("bw")).setExecutor(this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull org.bukkit.command.Command command, @NotNull String label, String[] args) {
        Player player = (Player) sender;
        if (command == getCommand("bw")) {
            if (args.length == 0) {
                // 使用 Adventure Component
                Component message = Component.text()
                        .content("Bedwars2025已加载，输入 /bw help 来查看帮助")
                        .color(NamedTextColor.YELLOW)
                        .build();
                sender.sendMessage(message);
                return true;
            }
            if (Objects.equals(args[0], "help")) {
                // 构建多行的帮助信息
                Component helpMessage = Component.text()
                        .append(Component.text("========== Bedwars2025 帮助 ==========\n").color(NamedTextColor.GOLD))
                        .append(Component.text("/bw help").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 显示此帮助信息\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bw join <房间名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 加入一个游戏房间\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bw leave").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 离开当前房间").color(NamedTextColor.WHITE))
                        .build();
                sender.sendMessage(helpMessage);
                return true;
            }
            /*
            if(Objects.equals(args[1],"join")){
                return true;
            }
            if(Objects.equals(args[1],"leave")){
                return true;
            }
            */
            return false;
        }
        if(command==getCommand("bwadmin")){
            if(args.length==0){
                Component message = Component.text()
                        .content("Bedwars2025已加载，输入 /bwadmin help 来查看帮助")
                        .color(NamedTextColor.YELLOW)
                        .build();
                sender.sendMessage(message);
            }
            if(Objects.equals(args[0],"help")){
                Component helpMessage = Component.text()
                        .append(Component.text("========== Bedwars2025 管理帮助 ==========\n").color(NamedTextColor.GOLD))
                        .append(Component.text("/bwadmin help").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 显示此帮助信息\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin forceJoin <房间名> <玩家名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 强制玩家加入一个游戏房间\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin leave <玩家名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 强制玩家离开当前房间\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin setLobby").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置主城\n").color(NamedTextColor.WHITE))
                        .append(Component.text("---Page 1/4---"))
                        .build();
                Component helpMessage2 = Component.text()
                        .append(Component.text("/bwadmin setupArena <世界名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 初始化竞技场\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin setWaitingSpawn").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置等待平台\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin createTeam <队名> <颜色>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 新建队伍\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin setSpawn <颜色>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置队伍出生点\n").color(NamedTextColor.WHITE))
                        .append(Component.text("---Page 2/4---"))
                        .build();
                Component helpMessage3 = Component.text()
                        .append(Component.text("/bwadmin setShop <颜色>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置队伍商店\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin setUpgrade <颜色>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置队伍升级\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin addGenerator <类型 iron/gold/diamond/emerald>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置资源生成点\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin save").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 保存竞技场设置\n").color(NamedTextColor.WHITE))
                        .append(Component.text("---Page3/4---"))
                        .build();
                Component helpMessage4 = Component.text()
                        .append(Component.text("/bwadmin setBed <颜色>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 设置床位置\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin enableArena <地图名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 启用竞技场\n").color(NamedTextColor.WHITE))
                        .append(Component.text("/bwadmin disabledArena <地图名>").color(NamedTextColor.YELLOW))
                        .append(Component.text(" - 启用竞技场\n").color(NamedTextColor.WHITE))
                        .append(Component.text("---Page4/4---"))
                        .build();
                if(args.length==1){
                    sender.sendMessage(helpMessage);
                    return true;
                }
                if(Objects.equals(args[1], "1")){
                    sender.sendMessage(helpMessage);
                    return true;
                }
                if(Objects.equals(args[1], "2")){
                    sender.sendMessage(helpMessage2);
                    return true;
                }
                if(Objects.equals(args[1], "3")){
                    sender.sendMessage(helpMessage3);
                    return true;
                }
                if(Objects.equals(args[1], "4")){
                    sender.sendMessage(helpMessage4);
                    return true;
                }
                return false;
            }
            if(Objects.equals(args[0],"setupArena")){
                Component errorMessage= Component.text("未知的参数! 使用/bwadmin setupArena <世界名> 初始化竞技场").color(NamedTextColor.RED);
                Component errorMessage2= Component.text("未找到世界! 使用/bwadmin setupArena <世界名> 初始化竞技场").color(NamedTextColor.YELLOW);
                if(args.length==1){
                    sender.sendMessage(errorMessage);
                }else{
                    String folderPath = "./"+args[1];
                    File folder = new File(folderPath);
                    if(! folder.exists() && folder.isDirectory()){
                        sender.sendMessage(errorMessage2);
                        return true;
                    }
                    mvCore.getApi().getWorldManager().importWorld(ImportWorldOptions.worldName(args[1]));
                    Option<MultiverseWorld> world = mvCore.getApi().getWorldManager().getWorld(args[1]);
                    player.teleportAsync(world.get().getSpawnLocation()).thenAccept(success -> {
                        if(success) {
                            player.sendMessage(Component.text("已将您传送到竞技场世界!")
                                    .color(NamedTextColor.GREEN));
                            player.setGameMode(GameMode.CREATIVE);
                        } else {
                            player.sendMessage(Component.text("传送失败，请重试!")
                                    .color(NamedTextColor.RED));
                        }
                    });
                    return true;
                }

            }
            if(Objects.equals(args[0],"setLobby")){
                if(args.length!=1){
                    Component errorMessage= Component.text("未知的参数! 使用/bwadmin setLobby 设置主城出生点").color(NamedTextColor.RED);
                    sender.sendMessage(errorMessage);
                    return true;
                }
                Location location = player.getLocation();

                return true;
            }
        }
        return false;
    }
}
