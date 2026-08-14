package at.felix.item;

import at.felix.Gollumsmp;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final RegistryKey<ItemGroup> GOLLUM_GROUP_KEY = RegistryKey.of(
            Registries.ITEM_GROUP.getKey(),
            Identifier.of(Gollumsmp.MOD_ID, "gollum_group")
    );

    public static final ItemGroup GOLLUM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.RED_ICE_SPHERE))
            .displayName(Text.translatable("itemGroup." + Gollumsmp.MOD_ID + ".gollum_group"))
            .build();

    public static void registerItemGroups() {
        Gollumsmp.LOGGER.info("Registering Item Groups for " + Gollumsmp.MOD_ID);
        Registry.register(Registries.ITEM_GROUP, GOLLUM_GROUP_KEY, GOLLUM_GROUP);
    }
}