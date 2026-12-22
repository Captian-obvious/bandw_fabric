package com.superduperdev2.bandw.block.entity;

import com.superduperdev2.bandw.logic.shield.Shield;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.nbt.NbtCompound;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ShieldBlockEntity extends BlockEntity {
    private Shield shield;
    private float size=0;
    private float strength=0;
    private float max_strength=0;
    private boolean active=true;
    public ShieldBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SHIELD_BLOCK_ENTITY,pos,state);
        this.shield=new Shield(new Vec3d(pos.getX(),pos.getY(),pos.getZ()),200.0f,1.0f);
    };
    public void initialize(){
        BiFunction<Float, Float, Void> changeHandler = (newSize, newStrength) -> {
            this.size=newSize;
            this.strength=newStrength;
            this.max_strength=this.shield.getMaxStrength();
            this.markChanged();
            return null;
        };
        Function<Float, Void> collapseHandler = (newSize) -> {
            this.markChanged();
            return null;
        };
        Function<Boolean, Void> activeChangedHandler = (isActive) -> {
            this.active=isActive;
            this.markChanged();
            return null;
        };
        this.shield.setChangeHandler(changeHandler);
        this.shield.setCollapseHandler(collapseHandler);
        this.shield.setActiveChangedHandler(activeChangedHandler);
    };
    @Override
    protected void writeNbt(NbtCompound nbt,RegistryWrapper.WrapperLookup registryLookup) {
        nbt.putFloat("size",this.shield.getSize());
        nbt.putFloat("strength",this.shield.getStrength());
        nbt.putFloat("maxStrength",this.shield.getMaxStrength());
        nbt.putBoolean("active",this.shield.getIsActive());
        super.writeNbt(nbt,registryLookup);
    };
    @Override
    protected void readNbt(NbtCompound nbt,RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        this.shield.setSize(nbt.getFloat("size"));
        this.shield.setStrength(nbt.getFloat("strength"));
        this.shield.setMaxStrength(nbt.getFloat("maxStrength"));
        this.shield.setIsActive(nbt.getBoolean("active"));
    };
    public void markChanged() {
        if (this.world != null) {
            this.world.markDirty(this.pos);
        };
        this.markDirty();
    };
    public Shield getShield(){
        return this.shield;
    };
    public float getSize() {
        return this.size;
    };
    public float getStrength() {
        return this.strength;
    };
    public float getMaxStrength() {
        return this.max_strength;
    };
    public boolean getIsActive() {
        return this.active;
    };
    public void setSize(float size) {
        this.shield.setSize(size);
    };
    public void setStrength(float strength) {
        this.shield.setStrength(strength);
    };
    public void setMaxStrength(float maxStrength) {
        this.shield.setMaxStrength(maxStrength);
    };
    public void setIsActive(boolean isActive) {
        this.shield.setIsActive(isActive);
    };
};