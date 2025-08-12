package sengine;

import java.util.Locale;

public class Instruction {
    private enum Kind { BASIC, SYNTHETIC }

    private final int number;   // 1-based
    private final Kind kind;    // B/S
    private final String label;
    private final String command;
    private final int cycles;

    private Instruction(int number, Kind kind, String label, String command, int cycles) {
        if (number < 1) throw new IllegalArgumentException("number must start at 1");
        if (cycles < 0) throw new IllegalArgumentException("cycles must be >= 0");
        this.number = number;
        this.kind = kind;
        this.label = label == null ? "" : label.trim();
        this.command = command == null ? "" : command;
        this.cycles = cycles;
    }
    // might be not relevant.
    public static Instruction basic(int number, String label, String command, int cycles) {
        return new Instruction(number, Kind.BASIC, label, command, cycles);
    }
    // might be not relevant.
    public static Instruction synthetic(int number, String label, String command, int cycles) {
        return new Instruction(number, Kind.SYNTHETIC, label, command, cycles);
    }

    public boolean isSynthetic() {
        return kind == Kind.SYNTHETIC;
    }

    public String toShowLine() {
        String kindChar = isSynthetic() ? "S" : "B";
        return String.format("# %d %s [%-5s] %s (%d)", number, kindChar, label, command, cycles);
    }

    public String labelText() { return label; }
    public String commandText() { return command; }

}
