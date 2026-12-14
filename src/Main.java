import java.nio.file.Path;
import java.io.IOException;
import java.util.List;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException { // Exception is then handled by the JVM
        if (args.length == 3 && args[0].equals("tree")) {
            if (args[1].equals("BST")) {
                runBST(Path.of(args[2]));
            } else if (args[1].equals("AVL")) {
                runAVL(Path.of(args[2]));
            } else {
                System.out.println("Unknown command");
            }
        } else if (args.length == 4) {
            if (args[0].equals("read")) {
                runRead(Path.of(args[1]));
            } else if (args[0].equals("relation")){
                // D
            } else if (args[0].equals("name")){
                // D
            } else {
                System.out.println("Unknown command");
            }
        } else {
            System.out.println("Unknown command");
        }
    }

    public static void runBST(Path file) throws IOException {
        BST tree = new BST();
        List<String> lines = Files.readAllLines(file);
        int number = 0;

        for (String line : lines) {
            line = line.trim();

            String[] parts = line.split(",");
            String operation = parts[0].trim();
            number++;

            if (operation.equalsIgnoreCase("op") && number == 1) {
                System.out.println("Line " + number + ": " + "Starting:");
                System.out.println();
                continue;
            } else if (operation.equalsIgnoreCase("INSERT")) {
                int key = readKey(parts[1].trim(), number);
                tree.insert(key);
                System.out.println("Line " + number + ": INSERT " + key + " OK");
            } else if (operation.equalsIgnoreCase("DELETE")) {
                int key = readKey(parts[1].trim(), number);
                boolean removed = tree.delete(key);
                System.out.println("Line " + number + ": DELETE " + key + (removed ? " SUCCESS" : " FAILURE"));
            } else if (operation.equalsIgnoreCase("CHANGE")) {
                int oldKey = readKey(parts[1].trim(), number);
                int newKey = readKey(parts[2].trim(), number);
                boolean changed = tree.changeKey(oldKey, newKey);
                System.out.println("Line " + number + ": CHANGE " + oldKey + " -> " + newKey + (changed ? " SUCCESS" : " FAILURE"));
            } else {
                System.out.println("Error: Invalid operation at line " + number);
                System.exit(1);
            }
            printList(tree.getInOrder());
            System.out.println();
        }

        System.out.println("Tree in preorder: ");
        printList(tree.getPreOrder());
        System.out.println();

        System.out.println("Tree in postorder: ");
        printList(tree.getPostOrder());
        System.out.println();

        System.out.println("Tree in tree form: ");
        tree.print();
    }

    public static void runAVL(Path file) throws IOException {
        AVL tree = new AVL();
        List<String> lines = Files.readAllLines(file);
        int number = 0;

        for (String line : lines) {
            line = line.trim();

            String[] parts = line.split(",");
            String operation = parts[0].trim();
            number++;

            if (operation.equalsIgnoreCase("op") && number == 1) {
                System.out.println("Line " + number + ": " + "Starting:");
                System.out.println();
                continue;
            } else if (operation.equalsIgnoreCase("INSERT")) {
                int key = readKey(parts[1].trim(), number);
                tree.insert(key);
                System.out.println("Line " + number + ": INSERT " + key + " OK");
            } else if (operation.equalsIgnoreCase("DELETE")) {
                int key = readKey(parts[1].trim(), number);
                boolean removed = tree.delete(key);
                System.out.println("Line " + number + ": DELETE " + key + (removed ? " SUCCESS" : " FAILURE"));
            } else if (operation.equalsIgnoreCase("CHANGE")) {
                int oldKey = readKey(parts[1].trim(), number);
                int newKey = readKey(parts[2].trim(), number);
                boolean changed = tree.changeKey(oldKey, newKey);
                System.out.println("Line " + number + ": CHANGE " + oldKey + " -> " + newKey + (changed ? " SUCCESS" : " FAILURE"));
            } else {
                System.out.println("Error: Invalid operation at line " + number);
                System.exit(1);
            }
            printList(tree.getInOrder());
            System.out.println();
        }

        System.out.println("Tree in preorder: ");
        printList(tree.getPreOrder());
        System.out.println();

        System.out.println("Tree in postorder: ");
        printList(tree.getPostOrder());
        System.out.println();

        System.out.println("Tree in tree form: ");
        tree.print();
    }

    public static void runRead(Path file) throws IOException {
        AVL tree = new AVL();
        List<String> lines = Files.readAllLines(file);
        int number = 0;

        for (String line : lines) {
            line = line.trim();

            String[] parts = line.split(",");
            String idString = parts[0].trim();
            String name = parts[1].trim();
            String genderString = parts[2].trim();
            String father_idString = parts[3].trim();
            String mother_idString = parts[4].trim();
            String spouse_idString = parts[5].trim();
            number++;

            if (idString.equalsIgnoreCase("id") && number == 1) {
                System.out.println("Line " + number + ": " + "Starting:");
                System.out.println();
                continue;
            }

            ArrayList<String> errors = new ArrayList<>();
            int id = readKey(idString, number);
            Integer father_id = father_idString.isEmpty() ? null : readKey(father_idString, number);
            Integer mother_id = mother_idString.isEmpty() ? null : readKey(mother_idString, number);
            Integer spouse_id = spouse_idString.isEmpty() ? null : readKey(spouse_idString, number);
            int gender = -1;
            if (id < 0) {
                errors.add("Invalid id at line " + number);
            }
            if (name.isEmpty()) {
                errors.add("Invalid name at line " + number);
            }
            if (genderString.isEmpty() || Set.of("MALE", "FEMALE", "UNKNOWN").contains(genderString.toUpperCase()) == false) {
                errors.add("Invalid gender at line " + number);
            } else {
                gender = switch (genderString.toUpperCase()) {
                    case "MALE" -> Person.Gender.MALE.ordinal();
                    case "FEMALE" -> Person.Gender.FEMALE.ordinal();
                    default -> Person.Gender.UNKNOWN.ordinal();
                };
            }
            if (father_id != null && father_id < 0) {
                errors.add("Invalid father id at line " + number);
            }
            if (mother_id != null && mother_id < 0) {
                errors.add("Invalid mother id at line " + number);
            }
            if (spouse_id != null && spouse_id < 0) {
                errors.add("Invalid spouse id at line " + number);
            }
            if ((father_id != null && father_id == id)
                    || (mother_id != null && mother_id == id)
                    || (spouse_id != null && spouse_id == id)) {
                errors.add("Self-reference at line " + number);
            }
            if (father_id != null && mother_id != null && father_id.equals(mother_id)) {
                errors.add("Father and mother IDs must differ at line " + number);
            }
            if (tree.getNode(id) != null) {
                errors.add("Duplicate id at line " + number);
            }

            if (!errors.isEmpty()) {
                for (String error : errors) {
                    System.out.println(error);
                }
                System.exit(1);
            } else {
                Person person = new Person(id, name, gender, father_id, mother_id, spouse_id);
                tree.insert(id);
            }
        }
    }

    private static int readKey(String value, int number) {
        String error = "Error: Invalid value at line " + number;
        int key = -1;

        if (value.isEmpty()) {
            System.out.println(error);
            System.exit(1);
        }

        try {
            key = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            System.out.println(error);
            System.out.println(e.getMessage());
            System.exit(1);
        }

        return key;
    }

    private static void printList(ArrayList<Node> list) {
        for (Node node : list) {
            System.out.print(node.getKey() + "(" + node.getCount() + ")");
            if (node != list.get(list.size() - 1)) {
                System.out.print(", ");
            } else {
                System.out.print(".");
            }
        }
        System.out.println();
    }
}
