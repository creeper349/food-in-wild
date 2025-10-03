package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.food_in_wild.block.bottleblocks.GlassBottleRegister;

import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.PotionItem;
import net.minecraft.potion.Potions;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

@Mixin(PotionItem.class)
public abstract class PotionBottleMixin extends Item {
    public PotionBottleMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    public void useOnBlock(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        World world = context.getWorld();
        BlockPos clickedPos = context.getBlockPos();
        BlockPos placePos = clickedPos.offset(context.getSide());
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        if (!world.isClient) {
            PotionContentsComponent potioncomponent = (PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
            if (potioncomponent.matches(Potions.WATER)) {
                ItemPlacementContext placementcontext = new ItemPlacementContext(context);
                if (world.getBlockState(placePos).canReplace(placementcontext)) {
                    if (world.getBlockState(placePos.down()).isSideSolidFullSquare(world, placePos, Direction.UP)) {
                        BlockState bottleblockstate = GlassBottleRegister.WATER_BOTTLE_BLOCK.getDefaultState();
                        world.setBlockState(placePos, bottleblockstate);
                        world.playSound(null, placePos, SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS);
                        if (!player.isCreative()) {
                            stack.decrement(1);
                        }
                        cir.setReturnValue(ActionResult.success(world.isClient));
                    }
                }
            }
        }
        cir.setReturnValue(ActionResult.PASS);
    }
}
