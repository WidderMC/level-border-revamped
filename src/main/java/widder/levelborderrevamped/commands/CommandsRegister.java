package widder.levelborderrevamped.commands;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.IntegerArgument;

public class CommandsRegister {

    public static void Register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) ->
                dispatcher.register(Commands.literal("Level-Border")
                        .then(Commands.literal("Version")
                                .executes(context -> Version.VersionCommand(context)))

                        .then(Commands.literal("Info")
                                .executes(context -> Info.InfoCommand(context)))

                        .then(Commands.literal("ResetXPbyDeath")
                                .executes(context ->
                                        ResetXPbyDeath.ResetXPAfterDeathCommand(context,true,false))
                                .then(Commands.literal("true")
                                        .executes(context ->
                                                ResetXPbyDeath.ResetXPAfterDeathCommand(
                                                        context,false, true)))
                                .then(Commands.literal("false")
                                        .executes(context ->
                                                ResetXPbyDeath.ResetXPAfterDeathCommand(
                                                        context,false,false))))

                        .then(Commands.literal("ResetBorderByDeath")
                                .executes(context ->
                                        ResetBorderByDeath.ResetBorderByDeathCommand(context,true,false))
                                .then(Commands.literal("true")
                                        .executes(context ->
                                                ResetBorderByDeath.ResetBorderByDeathCommand(
                                                        context,false, true)))
                                .then(Commands.literal("false")
                                        .executes(context ->
                                                ResetBorderByDeath.ResetBorderByDeathCommand(
                                                        context,false,false))))

                        .then(Commands.literal("EnableMod")
                                .executes(context ->
                                        EnableMod.EnableModCommand(context,true,false,""))
                                .then(Commands.literal("true")
                                        .executes(context ->
                                                EnableMod.EnableModCommand(
                                                        context,false,true,"")))
                                .then(Commands.literal("false")
                                        .executes(context ->
                                                EnableMod.EnableModCommand(
                                                        context,false,false,"")))
                                .then(Commands.literal("confirm")
                                        .executes(context ->
                                                EnableMod.EnableModCommand(context,false,true,"confirm"))))

                        .then(Commands.literal("OriginalNetherBorder")
                                .executes(context ->
                                        OriginalNetherBorder.OriginalNetherBorderCommand(context,true,false))
                                .then(Commands.literal("true")
                                        .executes(context ->
                                                OriginalNetherBorder.OriginalNetherBorderCommand(
                                                        context,false,true)))
                                .then(Commands.literal("false")
                                        .executes(context ->
                                                OriginalNetherBorder.OriginalNetherBorderCommand(
                                                        context,false,false))))

                        .then(Commands.literal("StartSize")
                                .executes(context ->
                                        StartSize.StartSizeCommand(context,true,0))
                                .then(Commands.argument("value", IntegerArgument.integer(1))
                                        .executes(context ->
                                                StartSize.StartSizeCommand(
                                                        context,false,IntegerArgument.getInteger(context,"value")))))

                        .then(Commands.literal("BlocksPerLevel")
                                .executes(context ->
                                        BlocksPerLevel.BlocksPerLevelCommand(context,true,0))
                                .then(Commands.argument("value",IntegerArgument.integer(1))
                                        .executes(context ->
                                                BlocksPerLevel.BlocksPerLevelCommand(
                                                        context,false,IntegerArgument.getInteger(context,"value")))))

                        .then(Commands.literal("AutoExpand")
                                .executes(context ->
                                        AutoExpand.AutoExpandCommand(context,true,false))
                                .then(Commands.literal("true")
                                        .executes(context ->
                                                AutoExpand.AutoExpandCommand(
                                                        context,false,true)))
                                .then(Commands.literal("false")
                                        .executes(context ->
                                                AutoExpand.AutoExpandCommand(
                                                        context,false,false))))

                        .then(Commands.literal("Expand")
                                .executes(context ->
                                        Expand.ExpandCommand(context)))
                )
        );
    }
}