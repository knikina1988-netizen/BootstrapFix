package ru.fix;

import org.bukkit.plugin.java.JavaPlugin;
import java.lang.reflect.Method;

public class BootstrapFix extends JavaPlugin {
    @Override
    public void onLoad() {
        try {
            Class<?> bootstrapClass = Class.forName("net.minecraft.server.Bootstrap");
            Method bootStrapMethod = bootstrapClass.getMethod("bootStrap");
            bootStrapMethod.invoke(null);
            getLogger().info("Bootstrap успешно инициализирован заранее!");
        } catch (Exception e) {
            getLogger().warning("Не удалось вызвать Bootstrap: " + e.getMessage());
        }
    }
}
