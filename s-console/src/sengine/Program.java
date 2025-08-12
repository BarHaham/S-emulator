package sengine;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Program {
    private final String name;
    private final List<Instruction> instructions = new ArrayList<>();

    public Program(String name) {
        this.name = name;
    }

    public void addInstruction(Instruction ins) {
        instructions.add(ins);
    }

  public String toShowText() {
        StringBuilder sb = new StringBuilder();
        sb.append("PROGRAM: ").append(name).append("\n");

        List<String> inputs = collectInputs(instructions);
        List<String> labels = collectLabels(instructions);

        sb.append("INPUTS: ");
        sb.append(String.join(", ", inputs));
        sb.append("\n");

        sb.append("LABELS: ");
        sb.append(String.join(", ", labels));
        sb.append("\n");

        for (Instruction ins : instructions) {
            sb.append(ins.toShowLine()).append("\n");
        }
        return sb.toString().trim();
    }

    private static List<String> collectInputs(List<Instruction> insList) {
        LinkedHashSet<String> set = new LinkedHashSet<>();
        Pattern p = Pattern.compile("\\bx(\\d+)\\b");
        for (Instruction ins : insList) {
            Matcher m = p.matcher(ins.commandText());
            while (m.find()) set.add("x" + m.group(1));
        }
        return new ArrayList<>(set);
    }


    private static List<String> collectLabels(List<Instruction> insList) {
        LinkedHashSet<String> seenKeys = new LinkedHashSet<>();
        List<String> out = new ArrayList<>();
        boolean sawExit = false;

        Pattern gotoTarget = Pattern.compile("\\bgoto\\s+([A-Za-z_]\\w*)\\b", Pattern.CASE_INSENSITIVE);

        for (Instruction ins : insList) {
            String lbl = ins.labelText();
            if (lbl != null && !lbl.isBlank()) {
                String key = lbl.toLowerCase(Locale.ROOT);
                if (key.equals("exit")) {
                    sawExit = true;
                } else if (seenKeys.add(key)) {
                    out.add(lbl);
                }
            }

            Matcher mg = gotoTarget.matcher(ins.commandText());
            if (mg.find()) {
                String target = mg.group(1);
                String key = target.toLowerCase(Locale.ROOT);
                if (key.equals("exit")) {
                    sawExit = true;
                } else if (seenKeys.add(key)) {
                    out.add(target);
                }
            }
        }

        if (sawExit) out.add("EXIT");
        return out;
    }
}
