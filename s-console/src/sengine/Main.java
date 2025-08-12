package sengine;

public class Main {
    public static void main(String[] args) {
        Program p = new Program("Sample");

        p.addInstruction(Instruction.basic(1, "L3",  "IF x1 != 0 GOTO L34", 2));
        p.addInstruction(Instruction.basic(2, "L34", "x2 <- x2 - 1", 1));
        p.addInstruction(Instruction.synthetic(3, "", "y <- 0 (1)", 3));

        System.out.println(p.toShowText());
    }
}
