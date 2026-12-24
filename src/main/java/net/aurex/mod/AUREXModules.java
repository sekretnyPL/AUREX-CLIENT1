
package net.aurex.mod;

import java.util.LinkedHashMap;
import java.util.Map;

public class AUREXModules {

    private static final Map<String, Boolean> modules =
            new LinkedHashMap<>();

    static {
        add("FPS", true);
        add("XYZ", true);
        add("Direction", true);
        add("Biome", true);
        add("Ping", true);

        add("Fullbright", false);
        add("Custom Crosshair", false);
        add("Block Overlay", false);
        add("Item Physics", false);
        add("Animations", false);

        add("Hit Color", false);
        add("Hit Particles", false);
        add("Damage Indicator", false);

        add("Sprint", false);
        add("No Jump Delay", false);

        add("Client Theme", false);
    }

    private static void add(String name, boolean enabled) {
        modules.put(name, enabled);
    }

    public static boolean isEnabled(String name) {
        return modules.getOrDefault(name, false);
    }

    public static void toggle(String name) {
        modules.put(name, !isEnabled(name));
    }

    public static void setEnabled(String name, boolean enabled) {
        modules.put(name, enabled);
    }

    public static Map<String, Boolean> getModules() {
        return Map.copyOf(modules);
    }
}
