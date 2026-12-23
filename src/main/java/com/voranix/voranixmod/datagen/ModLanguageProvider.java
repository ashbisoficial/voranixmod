package com.voranix.voranixmod.datagen;

import com.voranix.voranixmod.VoranixMod;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

/**
 * Unlike every other datagen provider in this project (blockstates, item models, recipes, tags),
 * which each module generates for itself, translations for one locale all have to land in a single
 * file - {@code assets/voranixmod/lang/en_us.json} - because that is the one path the game actually
 * reads per modid+locale; Minecraft has no mechanism to merge several lang files for the same
 * namespace at runtime. Letting {@code OttokeModule} and {@code VoranixCoinsModule} each register
 * their own {@code LanguageProvider} for {@code en_us} used to throw ("Duplicate provider") once both
 * existed, and after renaming them apart to dodge that, the second one to run at datagen time simply
 * overwrote the first's output - neither module's {@code LanguageProvider} knew the other's entries
 * existed. Since the file itself can only have one owner, that owner lives here, at the
 * {@code VoranixMod} umbrella level that already knows about every module - not inside either module,
 * which would create the exact cross-module coupling those modules are supposed to avoid.
 */
public final class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, VoranixMod.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {






        // Mod compatibility (see the com.voranix.ottoke.compat package): only ever read by JEI/EMI/Jade
        // if that specific mod is installed, but generated unconditionally like every other key here.

        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_ESTANO.get(), "Tin Coin");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_SILVER.get(), "Silver Coin");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_GOLD.get(), "Gold Coin");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_MITHRIL.get(), "Mithril Coin");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_ORICALCO.get(), "Orichalcum Coin");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_AJNA.get(), "Ajna Coin");
        add("itemGroup.voranixcoins", "Voranix Coins");



        add(com.voranix.voranixmod.common.registration.ModMobEffects.GROW.get(), "Grow");
        add(com.voranix.voranixmod.common.registration.ModMobEffects.SHRINK.get(), "Shrink");

    }
}
