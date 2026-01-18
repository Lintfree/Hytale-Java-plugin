package net.lintfree.exampleplugin

import com.hypixel.hytale.logger.HytaleLogger
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit

class ExamplePlugin(init: JavaPluginInit) : JavaPlugin(init) {
	init {
		LOGGER.atInfo().log("Hello from %s version %s", this.name, this.manifest.version.toString())
	}

	override fun setup() {
		this.commandRegistry
			.registerCommand(ExampleCommand(this.name, this.manifest.version.toString()))
	}

	companion object {
		private val LOGGER = HytaleLogger.forEnclosingClass()
	}
}