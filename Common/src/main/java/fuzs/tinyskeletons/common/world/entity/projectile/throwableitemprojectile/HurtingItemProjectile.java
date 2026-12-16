package fuzs.tinyskeletons.common.world.entity.projectile.throwableitemprojectile;

import fuzs.tinyskeletons.common.init.ModRegistry;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableBallProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class HurtingItemProjectile extends ThrowableBallProjectile {

    public HurtingItemProjectile(EntityType<? extends HurtingItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public HurtingItemProjectile(Level level, LivingEntity shooter, ItemStack itemStack) {
        super(ModRegistry.THROWN_ITEM_ENTITY_TYPE.value(), shooter, level, itemStack);
    }

    public HurtingItemProjectile(Level level, double x, double y, double z, ItemStack itemStack) {
        super(ModRegistry.THROWN_ITEM_ENTITY_TYPE.value(), x, y, z, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.AIR;
    }

    @Override
    protected int getDamage(EntityHitResult hitResult) {
        return 0;
    }

    @Override
    public void tick() {
        if (this.getItem().isEmpty()) {
            this.discard();
        } else {
            super.tick();
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == EntityEvent.DEATH && this.getItem().isEmpty()) {
            return;
        }

        super.handleEntityEvent(id);
    }
}
