package at.dogan.hytaleFirst;

import at.dogan.hytaleFirst.commands.HalloCommand;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class HytaleFirst extends JavaPlugin {

    private static HytaleFirst instance;

    public static HytaleFirst get() {
        return instance;
    }

    public HytaleFirst(@NonNullDecl JavaPluginInit init) {
        super(init);

        instance = this;
    }

    @Override
    protected void setup() {
        this.getCommandRegistry().registerCommand(new HalloCommand());

        this.getLogger().atInfo().log(this.getManifest().getName() + " loaded (Version:" + getManifest().getVersion().toString() + ")");
    }
}
