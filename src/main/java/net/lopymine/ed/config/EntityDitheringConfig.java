package net.lopymine.ed.config;

import java.util.Map.Entry;
import lombok.*;
import net.lopymine.ed.config.entity.*;
import net.lopymine.mossylib.loader.MossyLoader;
import net.lopymine.mossylib.utils.*;
import net.lopymine.ed.EntityDithering;
import net.lopymine.ed.config.distance.DitheringDataConfig;
import net.lopymine.ed.dithering.DitheringManager;
import net.minecraft.resources.*;
import net.minecraft.world.entity.*;
import net.minecraft.core.registries.BuiltInRegistries;
import org.slf4j.*;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.io.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

import static net.lopymine.mossylib.utils.CodecUtils.option;

@Getter
@Setter
@AllArgsConstructor
public class EntityDitheringConfig {

	public static final EntityIdentifier MY_PLAYER = CustomEntityIdentifier.of("my_player");

	public static final Codec<EntityDitheringConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			option("mod_enabled", true, Codec.BOOL, EntityDitheringConfig::isModEnabled),
			option("culling_enabled", true, Codec.BOOL, EntityDitheringConfig::isCullingEnabled),
			option("hide_entities", getStandardHideEntitiesSet(), Identifier.CODEC, EntityDitheringConfig::getHideEntities),
			option("dithering_data", DitheringDataConfig.getNewInstance(), DitheringDataConfig.CODEC, EntityDitheringConfig::getDitheringDataConfig)
	).apply(instance, EntityDitheringConfig::new));

	private static final File CONFIG_FILE = MossyLoader.getConfigDir().resolve(EntityDithering.MOD_ID + ".json5").toFile();
	private static final Logger LOGGER = LoggerFactory.getLogger(EntityDithering.MOD_NAME + "/Config");
	private static EntityDitheringConfig INSTANCE;

	private boolean modEnabled;
	private boolean cullingEnabled;
	private HashSet<Identifier> hideEntities;
	private DitheringDataConfig ditheringDataConfig;

	private static HashSet<Identifier> getStandardHideEntitiesSet() {
		HashSet<Identifier> identifiers = new HashSet<>();
		for (Entry<ResourceKey<EntityType<?>>, EntityType<?>> entry : BuiltInRegistries.ENTITY_TYPE.entrySet()) {
			if (entry.getValue().isAllowedInPeaceful()) {
				identifiers.add(entry.getKey().identifier());
			}
		}
		//? if >=26.2 {
		/*identifiers.add(BuiltInRegistries.ENTITY_TYPE.getKey(EntityTypes.PLAYER));
		*///?} else {
		identifiers.add(BuiltInRegistries.ENTITY_TYPE.getKey(EntityType.PLAYER));
		 //?}
		identifiers.add(MY_PLAYER.id());
		return identifiers;
	}

	private EntityDitheringConfig() {
		throw new IllegalArgumentException();
	}

	public static EntityDitheringConfig getInstance() {
		return INSTANCE == null ? reload() : INSTANCE;
	}

	public static EntityDitheringConfig reload() {
		return INSTANCE = read();
	}

	public static EntityDitheringConfig getNewInstance() {
		return CodecUtils.parseNewInstanceHacky(CODEC);
	}

	private static EntityDitheringConfig read() {
		return ConfigUtils.readConfig(CODEC, CONFIG_FILE, LOGGER);
	}

	public void saveAsync() {
		CompletableFuture.runAsync(this::save);
	}

	public void save() {
		DitheringManager.loadEntityTypes(this);
		ConfigUtils.saveConfig(this, CODEC, CONFIG_FILE, LOGGER);
	}
}
