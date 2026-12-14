public class AVL extends BST {
    public AVL() {
        super();
    }

    public AVL(Node root) {
        super(root);
    }

    @Override
    public void insert(Node node) {
        super.insert(node);

        rebalanceUp(node);
    }

    @Override
    public boolean delete(Node node) {
        if (node == null || !contains(node)) {
            return false;
        }

        if (node.getCount() > 1) {
            return super.delete(node);
        }

        Node start = node.getParent();

        if (node.getLeft() != null && node.getRight() != null) {
            Node successor = node.getRight();
            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }
            start = (successor.getParent() == node) ? successor : successor.getParent();
        } else if (start == null) {
            start = (node.getLeft() != null) ? node.getLeft() : node.getRight();
        }

        boolean success = super.delete(node);
        if (success) {
            rebalanceUp(start);
        }
        return success;
    }

    private int balanceFactor(Node node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = node.getLeft() == null ? 0 : node.getLeft().getHeight();
        int rightHeight = node.getRight() == null ? 0 : node.getRight().getHeight();
        return leftHeight - rightHeight;
    }

    private void rebalance(Node node) {
        if (node == null) {
            return;
        }

        int bf = balanceFactor(node);
        if (bf > 1) {
            if (balanceFactor(node.getLeft()) < 0) {
                rotateLeft(node.getLeft()); // LR
            }
            rotateRight(node); // LL (or finish LR)
        } else if (bf < -1) {
            if (balanceFactor(node.getRight()) > 0) {
                rotateRight(node.getRight()); // RL
            }
            rotateLeft(node); // RR (or finish RL)
        }
    }

    private void rebalanceUp(Node node) {
        while (node != null) {
            rebalance(node);
            node = node.getParent();
        }
    }

    private void rotateLeft(Node node) {
        rotate(node, true);
    }

    private void rotateRight(Node node) {
        rotate(node, false);
    }

    private void rotate(Node node, boolean isLeft) {
        if (node == null) {
            return;
        }

        Node newTop = isLeft ? node.getRight() : node.getLeft();
        if (newTop == null) {
            return;
        }

        Node newMiddle = isLeft ? newTop.getLeft() : newTop.getRight();
        Node parent = node.getParent();
        
        // newTop goes above
        if (isLeft) {
            newTop.setLeft(node);
        } else {
            newTop.setRight(node);
        }
        node.setParent(newTop);

        // newMiddle becomes the missing child of node (if it exists)
        if (isLeft) {
            node.setRight(newMiddle);
        } else {
            node.setLeft(newMiddle);
        }
        if (newMiddle != null) {
            newMiddle.setParent(node);
        }

        // Establish the newTop - parent connection
        newTop.setParent(parent);
        if (parent == null) {
            root = newTop;
        } else if (parent.getLeft() == node) {
            parent.setLeft(newTop);
        } else {
            parent.setRight(newTop);
        }

        updateHeightsUp(node);
    }
}
