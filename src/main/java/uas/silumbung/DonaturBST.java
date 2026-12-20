package uas.silumbung;

public class DonaturBST {
    public static class Donatur {
        public final int id;
        public final String nama;
        public final int totalDonasi;

        public Donatur(int id, String nama, int totalDonasi) {
            this.id = id;
            this.nama = nama;
            this.totalDonasi = totalDonasi;
        }

        @Override
        public String toString() {
            return String.format("ID=%d | %s | total=%d", id, nama, totalDonasi);
        }
    }

    private static class Node {
        Donatur data;
        Node left, right;
        Node(Donatur data) { this.data = data; }
    }

    private Node root;

    public void insert(Donatur d) {
        root = insert(root, d);
    }

    private Node insert(Node n, Donatur d) {
        if (n == null) return new Node(d);
        if (d.id < n.data.id) n.left = insert(n.left, d);
        else if (d.id > n.data.id) n.right = insert(n.right, d);
        return n;
    }

    public Donatur search(int id) {
        Node curr = root;
        while (curr != null) {
            if (id == curr.data.id) return curr.data;
            curr = (id < curr.data.id) ? curr.left : curr.right;
        }
        return null;
    }

    // Fitur pengayaan: hapus simpul BST termasuk kasus 2 anak
    public void delete(int id) {
        root = delete(root, id);
    }

    private Node delete(Node n, int id) {
        if (n == null) return null;
        if (id < n.data.id) {
            n.left = delete(n.left, id);
        } else if (id > n.data.id) {
            n.right = delete(n.right, id);
        } else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node pengganti = minNode(n.right);
            n.data = pengganti.data;
            n.right = delete(n.right, pengganti.data.id);
        }
        return n;
    }

    private Node minNode(Node n) {
        while (n.left != null) n = n.left;
        return n;
    }

    public void inorder() { inorder(root); System.out.println(); }
    private void inorder(Node n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print("[" + n.data.id + ":" + n.data.nama + "] ");
        inorder(n.right);
    }

    public void preorder() { preorder(root); System.out.println(); }
    private void preorder(Node n) {
        if (n == null) return;
        System.out.print("[" + n.data.id + ":" + n.data.nama + "] ");
        preorder(n.left);
        preorder(n.right);
    }

    public void postorder() { postorder(root); System.out.println(); }
    private void postorder(Node n) {
        if (n == null) return;
        postorder(n.left);
        postorder(n.right);
        System.out.print("[" + n.data.id + ":" + n.data.nama + "] ");
    }

    public Donatur min() {
        if (root == null) return null;
        Node curr = root;
        while (curr.left != null) curr = curr.left;
        return curr.data;
    }

    public Donatur max() {
        if (root == null) return null;
        Node curr = root;
        while (curr.right != null) curr = curr.right;
        return curr.data;
    }
}