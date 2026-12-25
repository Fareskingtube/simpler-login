package io.github.fareskingtube.simpler_login.platform.fabric;

//? fabric {

import io.github.fareskingtube.simpler_login.SimplerLogin;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ModInitializer;

@Entrypoint("main")
public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		SimplerLogin.onInitialize();
		FabricEventSubscriber.registerEvents();
	}
}
//?}
