public class AVLTrees {

    // Node class
    static class Node {
        int data, height;
        Node left, right;

        Node(int data) {
            this.data = data;
            height = 1; // New node is initially added at leaf
        }
    }

    public static Node root;

    // Get height of a node
    public static int height(Node root) {
        if (root == null)
            return 0;
        return root.height;
    }

    // Right rotate subtree rooted with y
    public static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    // Left rotate subtree rooted with x
    public static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        // Return new root
        return y;
    }

    // Get Balance factor of node
    public static int getBalance(Node root) {
        if (root == null)
            return 0;
        return height(root.left) - height(root.right);
    }

    // Insert a node and balance the tree
    public static Node insert(Node root, int key) {
        // 1. Perform normal BST insert
        if (root == null)
            return new Node(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);
        else
            return root; // Duplicate keys not allowed

        // 2. Update height of this ancestor node
        root.height = 1 + Math.max(height(root.left), height(root.right));

        // 3. Get the balance factor
        int bf = getBalance(root);

        // 4. If node becomes unbalanced, then handle the 4 cases

        // Left Left Case
        if (bf > 1 && key < root.left.data)
            return rightRotate(root);

        // Right Right Case
        if (bf < -1 && key > root.right.data)
            return leftRotate(root);

        // Left Right Case
        if (bf > 1 && key > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Left Case
        if (bf < -1 && key < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        // Return the (unchanged) node pointer
        return root;
    }

    // Preorder traversal
    public static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Get the node with minimum value (left-most node in BST)
public static Node getMinNode(Node root) {
    Node curr = root;
    while (curr.left != null)
        curr = curr.left;
    return curr;
}

// Delete a node from AVL Tree
public static Node deleteNode(Node root, int key) {
    // STEP 1: Perform standard BST delete
    if (root == null)
        return root;

    // If the key to be deleted is smaller than the root's key,
    // then it lies in the left subtree
    if (key < root.data) {
        root.left = deleteNode(root.left, key);
    }
    // If the key to be deleted is greater than the root's key,
    // then it lies in the right subtree
    else if (key > root.data) {
        root.right = deleteNode(root.right, key);
    }
    // If key == root.data, this is the node to be deleted
    else {
        // Node with only one child or no child
        if (root.left == null || root.right == null) {
            Node temp = null;
            if (root.left != null)
                temp = root.left;
            else
                temp = root.right;

            // No child case
            if (temp == null) {
                temp = root;
                root = null;
            }
            // One child case
            else {
                root = temp; // Copy the contents of the non-empty child
            }
        } else {
            // Node with two children:
            // Get the inorder successor (smallest in the right subtree)
            Node temp = getMinNode(root.right);

            // Copy the inorder successor's data to this node
            root.data = temp.data;

            // Delete the inorder successor
            root.right = deleteNode(root.right, temp.data);
        }
    }

    // If the tree had only one node
    if (root == null)
        return root;

    // STEP 2: Update height of the current node
    root.height = Math.max(height(root.left), height(root.right)) + 1;

    // STEP 3: Get the balance factor
    int bf = getBalance(root);

    // STEP 4: Balance the node if unbalanced

    // Left Left Case
    if (bf > 1 && getBalance(root.left) >= 0)
        return rightRotate(root);

    // Left Right Case
    if (bf > 1 && getBalance(root.left) < 0) {
        root.left = leftRotate(root.left);
        return rightRotate(root);
    }

    // Right Right Case
    if (bf < -1 && getBalance(root.right) <= 0)
        return leftRotate(root);

    // Right Left Case
    if (bf < -1 && getBalance(root.right) > 0) {
        root.right = rightRotate(root.right);
        return leftRotate(root);
    }

    return root;
}

    // Main method
    public static void main(String[] args) {
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        /*
               AVL Tree:
                    30
                   /  \
                 20    40
                /  \     \
              10   25     50
        */

        System.out.print("Preorder traversal of AVL Tree: ");
        preorder(root);

        System.out.println("Preorder before deletion:");
        preorder(root);

        root = deleteNode(root, 30); // Delete node with 2 children

        System.out.println("\nPreorder after deletion of 30:");
        preorder(root);
    }
}
