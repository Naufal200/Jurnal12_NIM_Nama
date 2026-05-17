public class Main {
    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        // Input data
        tree.insert(23);
        tree.insert(10);
        tree.insert(5);
        tree.insert(8);
        tree.insert(11);
        tree.insert(4);
        tree.insert(7);

        // Output traversal
        System.out.println("Preorder : ");
        tree.preorder(tree.root);

        System.out.println("\n");

        System.out.println("Inorder : ");
        tree.inorder(tree.root);

        System.out.println("\n");

        System.out.println("Postorder : ");
        tree.postorder(tree.root);
    }
}