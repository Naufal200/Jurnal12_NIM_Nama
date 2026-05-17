public class BinaryTree {
    NodeTree root;

    public BinaryTree() {
        root = null;
    }

    // Method untuk menambahkan data ke tree
    public void insert(int data) {
        root = insertRec(root, data);
    }

    // Rekursif insert
    public NodeTree insertRec(NodeTree root, int data) {

        // Jika root kosong
        if (root == null) {
            root = new NodeTree(data);
            return root;
        }

        // Jika data lebih kecil masuk kiri
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        }

        // Jika data lebih besar masuk kanan
        else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    // Preorder
    public void preorder(NodeTree node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    // Inorder
    public void inorder(NodeTree node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    // Postorder
    public void postorder(NodeTree node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }
}