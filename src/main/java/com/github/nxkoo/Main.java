package com.github.nxkoo;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {

    public Main( @NonNullDecl JavaPluginInit init ) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();

        this.getCommandRegistry().registerCommand(new AbstractPlayerCommand("title", "Sends a title to the player") {
            @Override
            protected void execute( @NonNullDecl CommandContext commandContext, @NonNullDecl Store<EntityStore> store, @NonNullDecl Ref<EntityStore> ref, @NonNullDecl PlayerRef playerRef, @NonNullDecl World world ) {

                EventTitleUtil.showEventTitleToPlayer(
                        playerRef,
                        Message.translation("commands.hytaleproject.title"),
                        Message.raw("Subtitle"),
                        false
                );

            }
        });

        this.getEventRegistry().registerGlobal(AddPlayerToWorldEvent.class, (event -> {
            PlayerRef playerRef = event.getHolder().getComponent(PlayerRef.getComponentType());
            if ( playerRef != null ) {

                EventTitleUtil.showEventTitleToPlayer(
                        playerRef,
                        Message.translation("commands.hytaleproject.title"),
                        Message.raw("Subtitle"),
                        false
                );
            }
        }));
    }
}
