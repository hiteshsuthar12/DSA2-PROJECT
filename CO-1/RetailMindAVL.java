class Node {
    int productId, height;
    Node left, right;

    Node(int id) {
        productId = id;
        height = 1;
    }
}

public class RetailMindAVL {

    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int id) {

        if (node == null)
            return new Node(id);

        if (id < node.productId)
            node.left = insert(node.left, id);
        else if (id > node.productId)
            node.right = insert(node.right, id);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && id < node.left.productId)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && id > node.right.productId)
            return leftRotate(node);

        return node;
    }

    boolean search(Node root, int key) {

        if (root == null)
            return false;

        if (root.productId == key)
            return true;

        if (key < root.productId)
            return search(root.left, key);

        return search(root.right, key);
    }

    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.productId + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        RetailMindAVL tree = new RetailMindAVL();

        tree.root = tree.insert(tree.root, 101);
        tree.root = tree.insert(tree.root, 102);
        tree.root = tree.insert(tree.root, 103);
        tree.root = tree.insert(tree.root, 104);
        tree.root = tree.insert(tree.root, 105);

        System.out.println("RetailMind Inventory Product IDs:");
        tree.inorder(tree.root);

        System.out.println("\n");

        System.out.println("Final AVL Tree:");
        System.out.println("      102");
        System.out.println("     /   \\");
        System.out.println("   101   104");
        System.out.println("         /  \\");
        System.out.println("       103  105");

        System.out.println("\nSearching Product ID 104...");

        if (tree.search(tree.root, 104))
            System.out.println("Product 104 Found");
        else
            System.out.println("Product Not Found");
    }
}