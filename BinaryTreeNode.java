public class BinaryTreeNode {
    String value; // Can be an operator "+" or an operand "3"
    BinaryTreeNode parent;
    BinaryTreeNode left;
    BinaryTreeNode right;

    public BinaryTreeNode(String value) {
        this.value = value;
        this.parent = null;
        this.left = null;
        this.right = null;
    }

    /**
     * Performs a preorder traversal starting from this node.
     * (Visit Parent, then Left, then Right)
     * Outputs Prefix notation.
     */
    public void traversePreorder() {
        // 1. Visit this node
        System.out.print(this.value + " ");

        // 2. Recursively visit left child
        if (left != null) {
            left.traversePreorder();
        }

        // 3. Recursively visit right child
        if (right != null) {
            right.traversePreorder();
        }
    }

    /**
     * Performs an inorder traversal starting from this node.
     * (Visit Left, then Parent, then Right)
     * Outputs Infix notation.
     */
    public void traverseInorder() {
        // Optional parentheses for clarity
        if (left != null) {
            System.out.print("(");
            left.traverseInorder();
        }

        System.out.print(this.value);

        if (right != null) {
            right.traverseInorder();
            System.out.print(")");
        }
    }

    /**
     * Performs a postorder traversal starting from this node.
     * (Visit Left, then Right, then Parent)
     * Outputs Postfix notation.
     */
    public void traversePostorder() {
        if (left != null) {
            left.traversePostorder();
        }

        if (right != null) {
            right.traversePostorder();
        }

        System.out.print(this.value + " ");
    }
}