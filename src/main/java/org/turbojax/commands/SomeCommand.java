package org.turbojax.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import java.util.Collection;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.Nullable;
import org.turbojax.PluginPlayground;

public class SomeCommand implements BasicCommand {
    /*
    Quick BasicCommand breakdown:
    The BasicCommand interface is provided by papermc to simplify the process of creating commands.
    It follows a similar layout to the Bukkit command api, but brings in a few of the elements from Mojang's Brigadier API.

    An example of a bukkit command can be found in commands/SomeBukkit.java
    An example of a brigadier command can be found in commands/SomeBrigadier.java
     */

    /**
     * This function is what runs when someone executes the command.<br>
     * It is never used unless you register the command.
     * This registration should be done from the main plugin class, which is {@link PluginPlayground}.
     *
     * @param commandSourceStack The commandSourceStack of the command.
     * @param args The arguments of the command ignoring repeated spaces.
     */
    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        // Usages of CommandSourceStack

        // You can get the sender.  It is never null, but could be a block or an entity.
        commandSourceStack.getSender().sendMessage("hello");

        // You can get the executor.  It might be null.  I'm not sure what the executor is.
        commandSourceStack.getExecutor().sendMessage("hello");

        // The location of the block/entity that sent the command.
        // Not sure what this returns if the console runs the command...
        commandSourceStack.getLocation();

        // You can change the executor with this:
        commandSourceStack.withExecutor(Bukkit.getPlayer("TurboJax07"));

        // You can change the location with this:
        commandSourceStack.withLocation(new Location(Bukkit.getWorld("world"), 0, 0, 0));

        // Arguments
        // The argument are fairly simple.  A list of strings.  It's up to you what they mean and the order they should be interpreted.
        // For example, let's say we want a help message to be printed when the player does "/somecommand help"
        // We'd start by doing a check of the length of the arguments array.
        if (args.length == 0) return;
        // Here I'm just exiting the function, but you could make it do more.  Sometimes a command with no arguments will print the help menu.

        // Now we're going to check for our "help" argument.
        // I like to use equalsIgnoreCase when checking the strings, but you could make it case-sensitive.
        if (args[0].equalsIgnoreCase("help")) {
            // Now let's send the help message.
            // To send the player a message, we need to get the sender.
            CommandSender sender = commandSourceStack.getSender();

            // Now the sender can be an entity, the console, or a command block.  We don't really care what they are though, so lets just send them a help message.
            // This can be done in two ways
            // The first way is just by sending a string.
            sender.sendMessage("This is the help message");
            // The second way is by sending a Component.
            // Paper installs the kyori Adventure library for you, allowing you to make TextComponents that allow for colored or styled text without needing the section codes of regular formatting.
            sender.sendMessage(Component.text("This text is blue", NamedTextColor.BLUE));
        }
    }

    /**
     * Returns a collection of strings to suggest to the person typing the command.
     * These suggestions are generally based on previous arguments.
     *
     * @param commandSourceStack the commandSourceStack of the command
     * @param args the arguments of the command including repeated spaces
     * @return
     */
    @Override
    public Collection<String> suggest(CommandSourceStack commandSourceStack, String[] args) {
        return BasicCommand.super.suggest(commandSourceStack, args);
    }

    @Override
    public boolean canUse(CommandSender sender) {
        return BasicCommand.super.canUse(sender);
    }

    @Override
    public @Nullable String permission() {
        return BasicCommand.super.permission();
    }
}
