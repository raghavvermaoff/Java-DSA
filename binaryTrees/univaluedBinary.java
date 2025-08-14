import java.util.*;

class Node {
    int data;
    Node left, right;
    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class univaluedBinary {

    // 1. Check if Binary Tree is Univalued
    public boolean isUnivalued(Node root) {
        return root == null || isUnivaluedHelper(root, root.data);
    }

    private boolean isUnivaluedHelper(Node node, int value) {
        if (node == null) return true;
        if (node.data != value) return false;
        return isUnivaluedHelper(node.left, value) && isUnivaluedHelper(node.right, value);
    }

    // 2. Invert Binary Tree
    public Node invertTree(Node root) {
        if (root == null) return null;
        Node left = invertTree(root.left);
        Node right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

    // 3. Delete Leaf Nodes with Value x
    public Node deleteLeafNodes(Node root, int target) {
        if (root == null) return null;
        root.left = deleteLeafNodes(root.left, target);
        root.right = deleteLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.data == target)
            return null;
        return root;
    }

    // 4. Find All Duplicate Subtrees
    Map<String, Integer> map = new HashMap<>();
    List<Node> duplicateRoots = new ArrayList<>();

    public List<Node> findDuplicateSubtrees(Node root) {
        serialize(root);
        return duplicateRoots;
    }

    private String serialize(Node node) {
        if (node == null) return "#";
        String serial = node.data + "," + serialize(node.left) + "," + serialize(node.right);
        map.put(serial, map.getOrDefault(serial, 0) + 1);
        if (map.get(serial) == 2) duplicateRoots.add(node);
        return serial;
    }

    // 5. Maximum Path Sum
    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(Node root) {
        maxGain(root);
        return maxSum;
    }

    private int maxGain(Node node) {
        if (node == null) return 0;
        int left = Math.max(0, maxGain(node.left));
        int right = Math.max(0, maxGain(node.right));
        int localMax = node.data + left + right;
        maxSum = Math.max(maxSum, localMax);
        return node.data + Math.max(left, right);
    }

    // Helper: Inorder Traversal
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    // MAIN FUNCTION TO RUN ALL CASES
    public static void main(String[] args) {
        univaluedBinary treeOps = new univaluedBinary();

        // Sample Tree for All Tasks:
        //         1
        //        / \
        //       2   3
        //          / \
        //         2   4

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left = new Node(2);
        root.right.right = new Node(4);

        System.out.println("1️⃣ Is Univalued Tree?");
        System.out.println(treeOps.isUnivalued(root));  // false

        System.out.println("\n2️⃣ Invert Tree (Inorder After Mirror):");
        treeOps.invertTree(root);
        treeOps.inorder(root);  // prints mirrored inorder

        // Reset the tree to original
        treeOps.invertTree(root);

        System.out.println("\n\n3️⃣ Delete Leaf Nodes with value = 2:");
        treeOps.deleteLeafNodes(root, 2);
        treeOps.inorder(root);  // prints tree after deletion

        System.out.println("\n\n4️⃣ Find Duplicate Subtrees:");
        // Tree with duplicates
        Node dupRoot = new Node(1);
        dupRoot.left = new Node(4);
        dupRoot.right = new Node(3);
        dupRoot.left.left = new Node(3);
        dupRoot.right.left = new Node(4);
        dupRoot.right.right = new Node(3);
        dupRoot.left.left.left = new Node(3);

        List<Node> duplicates = treeOps.findDuplicateSubtrees(dupRoot);
        for (Node node : duplicates) {
            System.out.print("Duplicate Subtree Root: " + node.data + "\n");
        }

        System.out.println("\n5️⃣ Maximum Path Sum:");
        Node maxSumRoot = new Node(4);
        maxSumRoot.left = new Node(2);
        maxSumRoot.right = new Node(7);
        System.out.println(treeOps.maxPathSum(maxSumRoot));  // Output: 13
    }
}

