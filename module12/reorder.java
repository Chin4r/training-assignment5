package module12;
class NodeA {
    int data;
    NodeA left, right;

    NodeA(int data) {
        this.data = data;
    }
}
public class reorder {

        NodeA root;

        void preorder(NodeA node) {
            if (node != null) {
                System.out.print(node.data + " ");
                preorder(node.left);
                preorder(node.right);
            }
        }

        public static void main(String[] args) {
            reorder t = new reorder();
            t.root = new NodeA(1);
            t.root.left = new NodeA(2);
            t.root.right = new NodeA(3);

            t.preorder(t.root);
        }
    }
}
