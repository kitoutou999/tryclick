package fr.swordtales.template;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

import fr.swordtales.clickevent.ClickEventRegistry;
import fr.swordtales.clickevent.PlayerClickEvent;
import com.hypixel.hytale.protocol.BlockPosition;
import com.hypixel.hytale.server.core.Message;
/**
 * This class serves as the entrypoint for your plugin. Use the setup method to register into game registries or add
 * event listeners.
 */
public class ExamplePlugin extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public ExamplePlugin(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Hello from " + this.getName() + " version " + this.getManifest().getVersion().toString());
    }

    @Override
    protected void setup() {
        LOGGER.atInfo().log("Setting up plugin " + this.getName());
        this.getCommandRegistry().registerCommand(new ExampleCommand(this.getName(), this.getManifest().getVersion().toString()));

        ClickEventRegistry.init(this).register(event -> {
        if (event.isRightClick()) {
            if (event.hasEntityTarget()) {
                event.getPlayerRef().sendMessage(Message.raw("Entity: " + event.getTargetUUID()));
            } else if (event.hasBlockTarget()) {
                BlockPosition block = event.getTargetBlock();
                event.getPlayerRef().sendMessage(Message.raw("Block: " + block.x + ", " + block.y + ", " + block.z));
            } else {
                event.getPlayerRef().sendMessage(Message.raw("Air"));
            }
        }
    });
    }
}