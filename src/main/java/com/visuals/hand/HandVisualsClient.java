package com.visuals.hand;

import net.fabricmc.api.ClientModInitializer;

public class HandVisualsClient implements ClientModInitializer {
    // Положение руки (X = право/лево, Y = верх/низ, Z = ближе/дальше)
    public static float mainHandX = 0.08f;
    public static float mainHandY = -0.05f;
    public static float mainHandZ = -0.10f;

    // Размер предмета в руке (0.80f = аккуратный компактный меч для PvP)
    public static float itemScale = 0.80f;

    // Поворот меча (градусы)
    public static float rotateX = -10.0f;
    public static float rotateY = 5.0f;
    public static float rotateZ = -8.0f;

    // Плавный доворот при взмахе
    public static float swingAngleMultiplier = 1.35f;

    @Override
    public void onInitializeClient() {
    }
}
