package dev.claude.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public final class Config {
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("claudevisuals.json");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	private Config() {
	}

	public static void load() {
		try {
			if (!Files.exists(FILE)) {
				return;
			}
			JsonObject obj = GSON.fromJson(Files.readString(FILE), JsonObject.class);
			if (obj == null) {
				return;
			}
			for (Modules.Module m : Modules.ALL) {
				if (obj.has(m.name)) {
					m.enabled = obj.get(m.name).getAsBoolean();
				}
			}
		} catch (Exception ignored) {
			// повреждённый конфиг — используем значения по умолчанию
		}
	}

	public static void save() {
		try {
			JsonObject obj = new JsonObject();
			for (Modules.Module m : Modules.ALL) {
				obj.addProperty(m.name, m.enabled);
			}
			Files.writeString(FILE, GSON.toJson(obj));
		} catch (Exception ignored) {
		}
	}
}
