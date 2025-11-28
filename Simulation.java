import java.util.LinkedList;
import java.util.Queue;

// Classe représentant une instruction
class Instruction {
    private final String text;

    public Instruction(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}

// Classe représentant un programme
class Programme {
    private final String name;
    private final Instruction[] instructions;
    private int pointer = 0; // index de la prochaine instruction

    public Programme(String name, Instruction[] instructions) {
        this.name = name;
        this.instructions = instructions;
    }

    public String getName() {
        return name;
    }

    public boolean isFinished() {
        return pointer >= instructions.length;
    }

    // Exécute une instruction
    public void executeOneInstruction() {
        if (!isFinished()) {
            System.out.println("   -> " + instructions[pointer].getText());
            pointer++;
        }
    }
}

public class Simulation {

    public static void main(String[] args) {

        
        // Création des programmes
        

        Programme P1 = new Programme("P1", new Instruction[]{
                new Instruction("x = 1"),
                new Instruction("y = 2"),
                new Instruction("z = (x + y) + 2")
        });

        Programme P2 = new Programme("P2", new Instruction[]{
                new Instruction("H = 4"),
                new Instruction("K = 8"),
                new Instruction("T = H"),
                new Instruction("H = K")
        });

        Programme P3 = new Programme("P3", new Instruction[]{
                new Instruction("I = 0"),
                new Instruction("J = 0"),
                new Instruction("J = I + 5"),
                new Instruction("J = I + 5"),
                new Instruction("J = I + 5")
        });

        // File pour l'ordonnancement
        Queue<Programme> queue = new LinkedList<>();
        queue.add(P1);
        queue.add(P2);
        queue.add(P3);

        int ms = 1; // temps en millisecondes

        
        // Début de la simulation
        
        while (!queue.isEmpty()) {

            Programme current = queue.poll();

            System.out.println("\n----- Temps ms = " + ms + " -----");
            System.out.println("Programme execute : " + current.getName());

            // Le processeur exécute 2 instructions par ms
            current.executeOneInstruction();
            current.executeOneInstruction();

            // Si le programme n'est pas fini, on le remet dans la file
            if (!current.isFinished()) {
                queue.add(current);
            } else {
                System.out.println("-> FIN de " + current.getName());
            }

            ms++;
        }

        System.out.println("\n===== Tous les programmes sont termines =====");
    }
}
