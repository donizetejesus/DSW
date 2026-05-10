public class DSWExample {

   
    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

 
    static class BST {
        Node root;

       
        public void insert(int key) {
            root = insertRec(root, key);
        }

        private Node insertRec(Node node, int key) {
            if (node == null) return new Node(key);
            if (key < node.key) node.left = insertRec(node.left, key);
            else if (key > node.key) node.right = insertRec(node.right, key);
            return node;
        }

     
        public void balanceDSW() {
            Node pseudoRoot = new Node(0);
            pseudoRoot.right = root;
            int n = createBackbone(pseudoRoot);
            createPerfectTree(pseudoRoot, n);
            root = pseudoRoot.right;
        }

        private int createBackbone(Node pseudoRoot) {
            Node grandParent = pseudoRoot;
            Node parent = pseudoRoot.right;
            int count = 0;
            while (parent != null) {
                if (parent.left != null) {
                    Node leftChild = parent.left;
                    parent.left = leftChild.right;
                    leftChild.right = parent;
                    grandParent.right = leftChild;
                    parent = leftChild;
                } else {
                    count++;
                    grandParent = parent;
                    parent = parent.right;
                }
            }
            return count;
        }

  
        private void createPerfectTree(Node pseudoRoot, int n) {
            int m = (int) Math.pow(2, Math.floor(Math.log(n + 1) / Math.log(2))) - 1;
            compress(pseudoRoot, n - m);
            for (int step = (n - m) / 2; step > 0; step /= 2) {
                compress(pseudoRoot, step);
            }
        }

        
        private void compress(Node grandParent, int count) {
            Node parent = grandParent.right;
            for (int i = 0; i < count; i++) {
                Node child = parent.right;
                parent.right = child.left;
                child.left = parent;
                grandParent.right = child;
                grandParent = child;
                parent = child.right;
            }
        }

       
        public void printSideways() {
            printSideways(root, 0);
        }

        private void printSideways(Node node, int level) {
            if (node == null) return;
            printSideways(node.right, level + 1);
            for (int i = 0; i < level; i++) System.out.print("   ");
            System.out.println(node.key);
            printSideways(node.left, level + 1);
        }

        public void printInOrder() {
            inOrderRec(root);
            System.out.println();
        }

        private void inOrderRec(Node node) {
            if (node != null) {
                inOrderRec(node.left);
                System.out.print(node.key + " ");
                inOrderRec(node.right);
            }
        }

        public void printPreOrder() {
            preOrderRec(root);
            System.out.println();
        }

        private void preOrderRec(Node node) {
            if (node != null) {
                System.out.print(node.key + " ");
                preOrderRec(node.left);
                preOrderRec(node.right);
            }
        }
    }

 
    public static void main(String[] args) {
        BST tree = new BST();
        int[] values = {5, 10, 15, 20, 23, 25, 28, 30, 40};

        for (int v : values) {
            tree.insert(v);
        }

        System.out.println("=== Árvore ANTES do balanceamento (degenerada) ===");
        tree.printSideways();
        System.out.print("\nEm-ordem antes: ");
        tree.printInOrder();
        System.out.print("Pré-ordem antes: ");
        tree.printPreOrder();

        tree.balanceDSW();

        System.out.println("\n=== Árvore DEPOIS do balanceamento DSW ===");
        tree.printSideways();
        System.out.print("\nEm-ordem depois: ");
        tree.printInOrder();
        System.out.print("Pré-ordem depois: ");
        tree.printPreOrder();
    }
}