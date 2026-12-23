package com.voranix.voranixmod.datagen;

import com.voranix.voranixmod.VoranixMod;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

/**
 * Spanish counterpart to {@link ModLanguageProvider} - see that class for why both modules'
 * translations live here instead of in each module's own datagen package. Ottoke never had a
 * Spanish translation before this; names here are the plain Spanish words the item IDs were already
 * written in (e.g. {@code banderilla_papa_cruda} -> "Banderilla de Papa Cruda"), not translations of
 * the English display names. Voranix Coins' six entries are Cameloth's original {@code es_es} values,
 * carried over unchanged from the standalone mod's jar.
 */
public final class ModLanguageProviderEs extends LanguageProvider {
    public ModLanguageProviderEs(PackOutput output) {
        super(output, VoranixMod.MODID, "es_es");
    }

    @Override
    protected void addTranslations() {







        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_ESTANO.get(), "Moneda de Estaño");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_SILVER.get(), "Moneda de Plata");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_GOLD.get(), "Moneda de Oro");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_MITHRIL.get(), "Moneda de Mithril");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_ORICALCO.get(), "Moneda de Oricalco");
        add(com.voranix.voranixcoins.common.registration.ModItems.COIN_AJNA.get(), "Moneda de Ajna");
        add("itemGroup.voranixcoins", "Monedas Voranix");



        add(com.voranix.voranixmod.common.registration.ModMobEffects.GROW.get(), "Agrandar");
        add(com.voranix.voranixmod.common.registration.ModMobEffects.SHRINK.get(), "Encoger");

    }
}
