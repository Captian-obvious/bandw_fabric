package com.normalorg.bandw.logic.corruption;

import com.normalorg.bandw.registry.CorruptionRegistry;
import com.normalorg.bandw.sound.ModSounds;
import net.minecraft.sound.SoundCategory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.block.BlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Random;

public class CorruptionManager {
    private static final Random random = new Random();
    public static void corruptArea(ServerWorld world, BlockPos center, int range) {
        Vec3d soundPos = Vec3d.ofBottomCenter(center);
        int blocksCorrupted = 0;
        for (BlockPos pos : BlockPos.iterate(center.add(-range, -range, -range), center.add(range, range, range))) {
            blocksCorrupted+=corruptBlock(world, pos);
        };
        int tendrilCount = 3 + random.nextInt(3); // 3 to 5 tendrils
        for (int i = 0; i < tendrilCount; i++) {
            spawnTendril(world, center, range + 8 + random.nextInt(8)); // Tendril length between 8 and 16
        };
        if (blocksCorrupted > 0) {
            world.playSound(null, soundPos.getX(), soundPos.getY(), soundPos.getZ(),
                ModSounds.CORRUPT, SoundCategory.PLAYERS, 1.0F, 1.0F);
        };
    };
    private static void spawnTendril(ServerWorld world, BlockPos origin, int length) {
        BlockPos pos = origin;
        int dx = random.nextInt(3) - 1;
        int dy = random.nextInt(2); // Prefer horizontal spread
        int dz = random.nextInt(3) - 1;
        if (dx == 0 && dz == 0) dx = 1; // Avoid null direction
        int[] directions = {-1, 0, 1};
        for (int i = 0; i < length; i++) {
            dx = directions[random.nextInt(3)];
            dz = directions[random.nextInt(3)];
            if (dx == 0 && dz == 0) dx = 1;
            dy = random.nextInt(4) == 0 ? 1 : 0; // Rare vertical step
            pos = pos.add(dx, dy, dz);
            corruptBlock(world, pos);
        };
    };
    private static int corruptBlock(ServerWorld world, BlockPos pos) {
        BlockState currentState = world.getBlockState(pos);
        Block corruptBlock = CorruptionRegistry.getReplacement(currentState.getBlock());
        if (corruptBlock != currentState.getBlock()) {
            world.setBlockState(pos, corruptBlock.getDefaultState());
            return 1;
        };
        return 0;
    };
};
