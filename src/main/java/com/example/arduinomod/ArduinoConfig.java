package com.example.arduinomod;

import net.minecraftforge.common.ForgeConfigSpec;

public class ArduinoConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<String> PORT_NAME;
    public static final ForgeConfigSpec.BooleanValue ENABLED;

    static {
        BUILDER.push("Arduino Settings");

        PORT_NAME = BUILDER.comment("Назва порту Arduino (наприклад: COM3 для Windows або /dev/ttyUSB0 для Linux)")
                .define("Port Name", "COM3");

        ENABLED = BUILDER.comment("Увімкнути чи вимкнути зв'язок з Arduino")
                .define("Enabled", true);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}