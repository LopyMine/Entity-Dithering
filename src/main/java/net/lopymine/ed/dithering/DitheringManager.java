package net.lopymine.ed.dithering;

import java.util.*;
import net.lopymine.dl.api.DitheringLibAPI;
import net.lopymine.dl.dithering.DitheringData;
import net.lopymine.ed.config.EntityDitheringConfig;
import net.lopymine.ed.config.distance.DitheringDataConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.Nullable;

public class DitheringManager {

	private static final Set<EntityType<?>> ENTITY_TYPES_WITH_DITHERING = new HashSet<>();
	private static boolean MY_PLAYER = false;

	private static final Set<String> VANILLA_STRING_TARGETS = Set.of(
			"core/rendertype_entity_*",
			"core/rendertype_armor_*",
			"core/rendertype_item_*"
	);

	private static final Set<Identifier> VANILLA_TARGETS = Set.of(
			Identifier.fromNamespaceAndPath("minecraft", "core/entity"),
			Identifier.fromNamespaceAndPath("minecraft", "core/item")
	);

	private static final Set<String> IRIS_TARGETS = Set.of("entities", "entitiestrans");

	public static void register() {
		DitheringLibAPI api = DitheringLibAPI.getInstance();
		api.getVanillaTargets().addAll(VANILLA_TARGETS);
		api.getIrisTargets().addAll(IRIS_TARGETS);
		//? if <=1.21.11 {
		api.getVanillaStringTargets().addAll(VANILLA_STRING_TARGETS);
		//?}

		DitheringManager.loadEntityTypes(EntityDitheringConfig.getInstance());
	}

	public static void loadEntityTypes(EntityDitheringConfig config) {
		ENTITY_TYPES_WITH_DITHERING.clear();

		MY_PLAYER = false;
		for (Identifier hideEntity : config.getHideEntities()) {
			if (hideEntity.equals(EntityDitheringConfig.MY_PLAYER.id())) {
				MY_PLAYER = true;
				continue;
			}
			Optional<Reference<EntityType<?>>> optional = BuiltInRegistries.ENTITY_TYPE.get(hideEntity);
			if (optional.isEmpty()) {
				continue;
			}
			EntityType<?> type = optional.get().value();
			ENTITY_TYPES_WITH_DITHERING.add(type);
		}
	}

	public static boolean shouldDither(EntityType<?> type, @Nullable UUID uuid) {
		LocalPlayer player = Minecraft.getInstance().player;
		if (player != null && player.getUUID().equals(uuid)) {
			return MY_PLAYER;
		}
		if (!ENTITY_TYPES_WITH_DITHERING.contains(type)) {
			return false;
		}
		return true;
	}

	public static void updateBuffer() {
		DitheringData data = DitheringLibAPI.getInstance().getData();
		DitheringDataConfig config = EntityDitheringConfig.getInstance().getDitheringDataConfig();
		data.setFar((float) config.getFar());
		data.setNear((float) config.getNear());
		data.setMinValue((float) config.getMinValue());
		data.setFixedValue(1.0F);
		data.setPixelSize((float) config.getPixelSize());
		data.push();
	}

}
