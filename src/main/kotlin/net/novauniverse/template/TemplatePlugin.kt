package net.novauniverse.template

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class TemplatePlugin : JavaPlugin() {
  override fun onEnable() {
    logger.info("TemplatePlugin has been enabled!")
  }

  override fun onDisable() {
    logger.info("TemplatePlugin has been disabled!")
  }
}
