package com.mineinabyss.idofront.serialization

import com.mineinabyss.idofront.serialization.helpers.RegistrySerializer
import com.mineinabyss.idofront.serialization.helpers.typedKeyNames
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import io.papermc.paper.registry.keys.DamageTypeKeys
import org.bukkit.damage.DamageType

object DamageTypeSerializer : RegistrySerializer<DamageType>(
    "com.mineinabyss.DamageType",
    { RegistryAccess.registryAccess().getRegistry(RegistryKey.DAMAGE_TYPE) },
    { typedKeyNames(DamageTypeKeys::class.java) },
)
