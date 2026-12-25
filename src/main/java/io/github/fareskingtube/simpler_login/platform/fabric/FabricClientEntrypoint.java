package io.github.fareskingtube.simpler_login.platform.fabric;

//? fabric {

import io.github.fareskingtube.simpler_login.SimplerLogin;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		SimplerLogin.onInitializeClient();
	}

}
//?}
