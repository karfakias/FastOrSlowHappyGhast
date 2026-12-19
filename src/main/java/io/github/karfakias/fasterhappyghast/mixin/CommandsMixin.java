package io.github.karfakias.fasterhappyghast.mixin;

import com.mojang.brigadier.CommandDispatcher;
import io.github.karfakias.fasterhappyghast.ModCommands;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public class CommandsMixin {
    @Inject(method = "registerVanillaCommands", at = @At("TAIL"))
    private static void fasterhappyghast$registerCommands(
            CommandDispatcher<CommandSourceStack> dispatcher,
            Commands.CommandSelection commandSelection,
            CommandBuildContext commandBuildContext,
            CallbackInfo ci
    ) {
        ModCommands.register(dispatcher);
    }
}
