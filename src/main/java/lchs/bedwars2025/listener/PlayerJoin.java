package lchs.bedwars2025.listener;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.time.Duration;

public class PlayerJoin implements Listener {

    @EventHandler
    void OnPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        // 播放升级音效
        player.playSound(Sound.sound()
                .type(Key.key("entity.player.levelup"))
                .source(Sound.Source.PLAYER)
                .volume(1.0f)
                .pitch(1.0f)
                .build());

        // 清除默认加入消息
        event.joinMessage(null);

        // 构建主标题：固定文本
        Component mainTitle = Component.text("野生的", NamedTextColor.GOLD);

        // 构建副标题：玩家名 + 固定文本
        Component subTitle = Component.text()
                .append(Component.text(player.getName(), NamedTextColor.YELLOW))
                .append(Component.text("出现了", NamedTextColor.GOLD))
                .build();

        // 显示标题
        player.showTitle(Title.title(
                mainTitle,
                subTitle,
                Title.Times.times(
                        Duration.ofMillis(500),    // 淡入时间
                        Duration.ofSeconds(2),     // 停留时间
                        Duration.ofMillis(500)     // 淡出时间
                )
        ));

    }
}