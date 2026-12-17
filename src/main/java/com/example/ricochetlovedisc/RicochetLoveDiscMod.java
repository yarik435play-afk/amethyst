package com.example.ricochetlovedisc;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class RicochetLoveDiscMod implements ModInitializer {
	public static final String MOD_ID = "ricochetlovedisc";

	public static final Identifier SOUND_ID = Identifier.of(MOD_ID, "music_disc.ricochet_love");
	public static final SoundEvent RICOCHET_LOVE_SOUND = SoundEvent.of(SOUND_ID);

	// Має збігатися з data/ricochetlovedisc/jukebox_song/ricochet_love.json
	public static final RegistryKey<JukeboxSong> SONG_KEY =
			RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "ricochet_love"));

	public static final RegistryKey<Item> DISC_KEY =
			RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "music_disc_ricochet_love"));

	public static Item DISC;

	@Override
	public void onInitialize() {
		Registry.register(Registries.SOUND_EVENT, SOUND_ID, RICOCHET_LOVE_SOUND);

		DISC = Registry.register(Registries.ITEM, DISC_KEY, new Item(
				new Item.Settings()
						.registryKey(DISC_KEY)
						.maxCount(1)
						.rarity(Rarity.RARE)
						.jukeboxPlayable(SONG_KEY)
		));

		// Креативне меню: вкладка "Tools & Utilities"
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(DISC));
	}
}
