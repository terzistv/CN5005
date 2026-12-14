import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BST {
    protected Node root;

    public BST() {
        root = null;
    }

    public BST(Node root) {
        insert(root);
    }

    public Node getRoot() {
        return root;
    }

    public void insert(int key) {
        insert(new Node(key, null));
    }

    public void insert(Node node) {
        if (node == null) {
            return;
        }

        if (root == null) {
            node.setLeft(null);
            node.setRight(null);
            node.setParent(null);
            node.setHeight(1);
            root = node;
            return;
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            if (node.getKey() == current.getKey()) {
                if (current != node) {
                    node.setLeft(null);
                    node.setRight(null);
                    node.setParent(null);
                    node.setHeight(1);
                }
                current.setCount(current.getCount() + 1);
                return;
            }
            parent = current;
            if (node.getKey() < current.getKey()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        node.setLeft(null);
        node.setRight(null);
        node.setParent(parent);
        node.setHeight(1);
        if (node.getKey() < parent.getKey()) {
            parent.setLeft(node);
        } else {
            parent.setRight(node);
        }
        updateHeightsUp(node);
    }

    public boolean delete(int key) {
        Node node = getNode(key);
        if (node == null) {
            return false;
        }
        return delete(node);
    }

    public boolean delete(Node node) {
        if (node == null || !contains(node)) {
            return false;
        }

        int count = node.getCount();
        if (count > 1) {
            node.setCount(count - 1);
            return true;
        }

        Node parent = node.getParent();
        boolean isLeft = parent != null && parent.getLeft() == node;
        if (node.getLeft() == null && node.getRight() == null) {
            if (parent == null) {
                root = null;
            } else if (isLeft) {
                parent.setLeft(null);
            } else {
                parent.setRight(null);
            }

            updateHeightsUp(parent);
            return true;
        } else if (node.getLeft() == null) {
            Node child = node.getRight();
            if (parent == null) {
                root = child;
            } else if (isLeft) {
                parent.setLeft(child);
            } else {
                parent.setRight(child);
            }

            child.setParent(parent);
            updateHeightsUp(child);
            return true;
        } else if (node.getRight() == null) {
            Node child = node.getLeft();
            if (parent == null) {
                root = child;
            } else if (isLeft) {
                parent.setLeft(child);
            } else {
                parent.setRight(child);
            }

            child.setParent(parent);
            updateHeightsUp(child);
            return true;
        } else {
            Node successor = node.getRight();
            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }

            Node successorParent = successor.getParent();
            if (successor != node.getRight()) {
                successorParent.setLeft(successor.getRight());
                if (successor.getRight() != null) {
                    successor.getRight().setParent(successorParent);
                }
                successor.setRight(node.getRight());
                node.getRight().setParent(successor);
            }

            successor.setLeft(node.getLeft());
            node.getLeft().setParent(successor);
            successor.setParent(node.getParent());
            if (node.getParent() == null) {
                root = successor;
            } else if (node.getParent().getLeft() == node) {
                node.getParent().setLeft(successor);
            } else {
                node.getParent().setRight(successor);
            }

            if (successorParent != node) {
                updateHeightsUp(successorParent);
            }
            updateHeightsUp(successor);
            return true;
        }
    }

    public boolean deleteAll(int key) {
        return deleteAll(getNode(key));
    }

    public boolean deleteAll(Node node) {
        if (node == null || !contains(node)) {
            return false;
        }

        node.setCount(1);
        delete(node);
        return true;
    }

    public boolean changeKey(int oldKey, int newKey) {
        Node oldNode = getNode(oldKey);
        if (oldNode == null) {
            return false;
        }

        Node newNode = getNode(newKey);
        if (newNode != null) {
            return changeNode(oldNode, newNode);
        } else {
            return changeNode(oldNode, new Node(newKey, null), true);
        }
    }

    public boolean changeNode(Node oldNode, Node newNode) {
        return changeNode(oldNode, newNode, false);
    }

    public boolean changeNode(Node oldNode, Node newNode, boolean ignoreNewCount) {
        if (oldNode == null || !contains(oldNode)) {
            return false;
        }
        if (newNode == null) {
            return false;
        }
        if (oldNode == newNode) {
            return true;
        }

        int oldCount = oldNode.getCount();
        deleteAll(oldNode);

        if (!contains(newNode)) {
            if(ignoreNewCount) {
                newNode.setCount(oldCount);
            } else {
                newNode.setCount(newNode.getCount() + oldCount);
            }
            insert(newNode);
        } else {
            newNode.setCount(newNode.getCount() + oldCount);
        }

        return true;
    }

    public Node getNode(int key) {
        Node current = root;
        while (current != null) {
            if (current.getKey() == key) {
                return current;
            }
            if (key < current.getKey()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return null;
    }

    public boolean contains(int key) {
        return getNode(key) != null;
    }

    public boolean contains(Node node) {
        return node != null && getNode(node.getKey()) == node;
    }

    public int getHeightOf(int key) {
        Node node = getNode(key);
        if (node == null) {
            return 0;
        }
        return node.getHeight();
    }

    public int getHeightOf(Node node) {
        if (node == null || !contains(node)) {
            return 0;
        }
        return node.getHeight();
    }

    protected void updateHeight(Node node) {
        if (node == null) {
            return;
        }
        int leftHeight = node.getLeft() == null ? 0 : node.getLeft().getHeight();
        int rightHeight = node.getRight() == null ? 0 : node.getRight().getHeight();
        node.setHeight(1 + Math.max(leftHeight, rightHeight));
    }

    protected void updateHeightsUp(Node node) {
        while (node != null) {
            updateHeight(node);
            node = node.getParent();
        }
    }

    public int count(int key) {
        Node node = getNode(key);
        if (node == null) {
            return 0;
        }
        return node.getCount();
    }

    public int count(Node node) {
        if (node == null || !contains(node)) {
            return 0;
        }
        return node.getCount();
    }

    public ArrayList<Node> getInOrder() {
        return getInOrder(root);
    }

    public ArrayList<Node> getInOrder(Node root) {
        ArrayList<Node> inOrder = new ArrayList<>();
        if (root != null && contains(root)) {
            collectInOrder(root, inOrder);
        }
        return inOrder;
    }

    private void collectInOrder(Node node, ArrayList<Node> inOrder) {
        if (node == null) {
            return;
        }
        collectInOrder(node.getLeft(), inOrder);
        inOrder.add(node);
        collectInOrder(node.getRight(), inOrder);
    }

    public ArrayList<Node> getPreOrder() {
        return getPreOrder(root);
    }

    public ArrayList<Node> getPreOrder(Node root) {
        ArrayList<Node> preOrder = new ArrayList<>();
        if (root != null && contains(root)) {
            collectPreOrder(root, preOrder);
        }
        return preOrder;
    }

    private void collectPreOrder(Node node, ArrayList<Node> preOrder) {
        if (node == null) {
            return;
        }
        preOrder.add(node);
        collectPreOrder(node.getLeft(), preOrder);
        collectPreOrder(node.getRight(), preOrder);
    }

    public ArrayList<Node> getPostOrder() {
        return getPostOrder(root);
    }

    public ArrayList<Node> getPostOrder(Node root) {
        ArrayList<Node> postOrder = new ArrayList<>();
        if (root != null && contains(root)) {
            collectPostOrder(root, postOrder);
        }
        return postOrder;
    }

    private void collectPostOrder(Node node, ArrayList<Node> postOrder) {
        if (node == null) {
            return;
        }
        collectPostOrder(node.getLeft(), postOrder);
        collectPostOrder(node.getRight(), postOrder);
        postOrder.add(node);
    }

    public ArrayList<Node> getLevelOrder() {
        return getLevelOrder(root);
    }

    public ArrayList<Node> getLevelOrder(Node root) {
        ArrayList<Node> levelOrder = new ArrayList<>();
        if (root != null && contains(root)) {
            Queue<Node> queue = new LinkedList<>();
            queue.add(root);

            while (!queue.isEmpty()) {
                Node current = queue.remove();
                levelOrder.add(current);

                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }
        }
        return levelOrder;
    }

    public void print() {
        print(root);
    }

    public void print(Node start) {
        if (start == null || !contains(start)) {
            return;
        }
        for (String line : buildArt(start).lines) {
            System.out.println(trimRight(line));
        }
    }

    private String nodeLabel(Node node) {
        return node.getKey() + "(" + node.getCount() + ")";
    }

    private Art buildArt(Node node) {
        String label = nodeLabel(node);
        Art left = node.getLeft() != null ? buildArt(node.getLeft()) : null;
        Art right = node.getRight() != null ? buildArt(node.getRight()) : null;

        if (left == null && right == null) {
            List<String> lines = new ArrayList<>();
            lines.add(label);
            return new Art(lines, label.length(), label.length() / 2);
        }

        int gap = 4;
        int leftWidth = left == null ? 0 : left.width;
        int rightWidth = right == null ? 0 : right.width;
        int leftMid = left == null ? 0 : left.mid;
        int rightMid = right == null ? 0 : leftWidth + gap + right.mid;

        int rootMid;
        if (left != null && right != null) {
            rootMid = (leftMid + rightMid) / 2;
        } else if (left != null) {
            rootMid = leftMid + Math.max(2, label.length() / 2);
        } else {
            rootMid = Math.max(label.length() / 2, rightMid - Math.max(2, label.length() / 2));
        }

        int rootStart = rootMid - label.length() / 2;
        int shift = 0;
        if (rootStart < 0) {
            shift = -rootStart;
            rootStart = 0;
            rootMid += shift;
            leftMid += shift;
            rightMid += shift;
        }

        int width = rootStart + label.length();
        if (left != null) {
            width = Math.max(width, shift + leftWidth);
        }
        if (right != null) {
            width = Math.max(width, shift + leftWidth + gap + rightWidth);
        }

        char[] rootLine = blank(width);
        put(rootLine, rootStart, label);

        char[] linkLine = blank(width);
        if (left != null) {
            int slashAt = Math.max(0, Math.min(width - 1, (rootMid + leftMid) / 2));
            if (slashAt >= rootMid) {
                slashAt = Math.max(0, rootMid - 1);
            }
            linkLine[slashAt] = '/';
        }
        if (right != null) {
            int backAt = Math.max(0, Math.min(width - 1, (rootMid + rightMid) / 2));
            if (backAt <= rootMid) {
                backAt = Math.min(width - 1, rootMid + 1);
            }
            linkLine[backAt] = '\\';
        }

        List<String> lines = new ArrayList<>();
        lines.add(new String(rootLine));
        lines.add(new String(linkLine));

        int childRows = 0;
        if (left != null) {
            childRows = Math.max(childRows, left.lines.size());
        }
        if (right != null) {
            childRows = Math.max(childRows, right.lines.size());
        }
        for (int i = 0; i < childRows; i++) {
            char[] row = blank(width);
            if (left != null && i < left.lines.size()) {
                put(row, shift, left.lines.get(i));
            }
            if (right != null && i < right.lines.size()) {
                put(row, shift + leftWidth + gap, right.lines.get(i));
            }
            lines.add(new String(row));
        }
        return new Art(lines, width, rootMid);
    }

    private static char[] blank(int width) {
        char[] chars = new char[width];
        Arrays.fill(chars, ' ');
        return chars;
    }

    private static void put(char[] row, int start, String text) {
        for (int i = 0; i < text.length() && start + i < row.length; i++) {
            if (start + i >= 0) {
                row[start + i] = text.charAt(i);
            }
        }
    }

    private static String trimRight(String line) {
        int end = line.length();
        while (end > 0 && line.charAt(end - 1) == ' ') {
            end--;
        }
        return line.substring(0, end);
    }

    private static final class Art {
        private final List<String> lines;
        private final int width;
        private final int mid;

        private Art(List<String> lines, int width, int mid) {
            this.lines = lines;
            this.width = width;
            this.mid = mid;
        }
    }
}