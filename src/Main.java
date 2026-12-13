import java.nio.file.Path;
import java.io.IOException;
import java.util.List;
import java.nio.file.Files;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException { // Exception is then handled by the JVM
        if (args.length == 3 && args[0].equals("tree")) {
            if (args[1].equals("BST")) {
                runBST(Path.of(args[2]));
            } else if (args[1].equals("AVL")) {
                runAVL(Path.of(args[2]));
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
