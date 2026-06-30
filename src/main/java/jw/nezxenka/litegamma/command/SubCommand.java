package jw.nezxenka.litegamma.command;

import java.util.Collections;
import java.util.List;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.Permission;

public interface SubCommand {
    List<String> getAliases();
    Permission getPermission();
    void onCommand(@NonNull CommandSender sender, @NonNull String[] args);

    default List<String> onTabComplete(
        @NonNull CommandSender sender,
        @NonNull String[] args
    ) {
        return Collections.emptyList();
    }
}
