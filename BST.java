class Node {
    Node left;
    Node right;
    int data;

    Node(int value) {
        this.data = value;
        this.right = null;
        this.left = null;
    }
}

class BST {

    Node insert(Node root, int val) {

        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    Node buildBST(int[] arr) {

        Node root = null;

        for (int var : arr) {
            root = insert(root, var);
        }

        return root;
    }

    void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        int[] arr = {4, 3, 5, 2, 1, 6, 7, 9};

        BST obj = new BST();

        Node root = obj.buildBST(arr);

        obj.inorder(root);
    }
}