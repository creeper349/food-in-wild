package com.food_in_wild.item;

import com.food_in_wild.effect.ModEffects;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

public class ChiliPepperSpray extends Item {
    public ChiliPepperSpray(Settings settings) {
        super(settings.maxDamage(20).maxCount(1));
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        return ActionResult.PASS;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        Vec3d start = user.getCameraPosVec(1.0F);
        Vec3d direction = user.getRotationVec(1.0F);
        Vec3d end = start.add(direction.multiply(10));
        HitResult hit = world.raycast(new RaycastContext(start, end, RaycastContext.ShapeType.OUTLINE, 
            RaycastContext.FluidHandling.NONE, user));
        if (hit.getType() == HitResult.Type.MISS) {
            return TypedActionResult.pass(stack);
        }
        world.playSound(user, start.x, start.y, start.z, SoundEvents.ENTITY_LLAMA_SPIT, SoundCategory.PLAYERS);
        if (world.isClient) {
            Random random = world.getRandom();
            Vec3d particleStart = start.add(direction.multiply(0.5));
            for (int i = 0; i < 15; i++) {
                double spread = 0.1;
                Vec3d velocity = direction
                    .add(random.nextGaussian() * spread, random.nextGaussian() * spread, random.nextGaussian() * spread)
                    .normalize()
                    .multiply(0.3);
                world.addParticle(
                    new DustParticleEffect(Vec3d.unpackRgb(16711680).toVector3f(), 1.0F),
                    particleStart.x, particleStart.y, particleStart.z,
                    velocity.x, velocity.y, velocity.z
                );
            }
        }
        if (!world.isClient) {
            Vec3d pos = hit.getPos();
            AreaEffectCloudEntity cloudEntity = new AreaEffectCloudEntity(world, pos.x, pos.y, pos.z);
            cloudEntity.addEffect(new StatusEffectInstance(ModEffects.SPICY, 200, 0));
            cloudEntity.addEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 0));
            cloudEntity.setRadius(2.0f);
            cloudEntity.setDuration(100);
            cloudEntity.setOwner(user);
            world.spawnEntity(cloudEntity);

            if (stack.getDamage() >= stack.getMaxDamage() - 1) {
                user.giveItemStack(new ItemStack(Items.GLASS_BOTTLE));
            }
            if (!user.isCreative()) {
                stack.damage(1, user, user.getPreferredEquipmentSlot(stack));
            }
            return TypedActionResult.success(stack, world.isClient);
        }
        return TypedActionResult.pass(stack);
    }
}
