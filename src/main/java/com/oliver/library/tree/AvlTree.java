package com.oliver.library.tree;

public class AvlTree <T extends Comparable<T>> extends BinarySearchTree<T> {

    //private DataStructures.AvlNode<T> root;

    public AvlTree(AvlNode<T> root) {
        this.root = root;
    }
    public AvlTree() {
        this.root = null;
    }


    @Override
    protected BstNode<T> createNode(T data) {
        return new AvlNode<>(data);
    }

    @Override
    public boolean insert(T data) {
        if (data == null) return false;

        boolean inserted = super.insert(data);
        if (!inserted) return false;

        AvlNode<T> node = (AvlNode<T>) findNode(data);
        if (node == null) return inserted;

        AvlNode<T> current = (AvlNode<T>) node.getParent();

        while (current != null) {
            updateHeight(current);

            int bf = current.getBalanceFactor();

            if (bf == 2 || bf == -2) {
                rebalance(current);
                break;
            }

            current = (AvlNode<T>) current.getParent();
        }
        if (node.getParent() == null)
            root = node;


        return true;
    }


    @Override
    public void delete(T data) {
        if (data == null) return;

        AvlNode<T> nodeToDelete = (AvlNode<T>) findNode(data);
        if (nodeToDelete == null) return;

        AvlNode<T> start;
        if (nodeToDelete.getLeftChild() == null || nodeToDelete.getRightChild() == null) {
            start = (AvlNode<T>) nodeToDelete.getParent();
        } else {
            BstNode<T> successor = nodeToDelete.getRightChild();
            while (successor.getLeftChild() != null)
                successor = successor.getLeftChild();
            start = (AvlNode<T>) successor.getParent();
        }

        super.delete(data);

        AvlNode<T> current = start;
        while (current != null) {
            int oldLeftHeight  = (current.getLeftChild()  != null) ? ((AvlNode<T>) current.getLeftChild()).getHeight()  : 0;
            int oldRightHeight = (current.getRightChild() != null) ? ((AvlNode<T>) current.getRightChild()).getHeight() : 0;
            int oldBF = oldLeftHeight - oldRightHeight;

            updateHeight(current);
            int newLeftHeight  = (current.getLeftChild()  != null) ? ((AvlNode<T>) current.getLeftChild()).getHeight()  : 0;
            int newRightHeight = (current.getRightChild() != null) ? ((AvlNode<T>) current.getRightChild()).getHeight() : 0;
            int newBF = newLeftHeight - newRightHeight;

            if (Math.abs(newBF) == 2) {
                rebalance(current);
                updateHeight(current);
            }

            if (Math.abs(newBF) == 1 && oldBF == 0) {
                updateHeight(current);
                break;
            }
            current = (AvlNode<T>) current.getParent();
        }

        if (root != null)
            updateHeight((AvlNode<T>) root);
    }


    public void rebalance(AvlNode<T> node) {
        int bf = node.getBalanceFactor();

        // Pravý ťažký
        if (bf == -2) {
            AvlNode<T> rightCh = (AvlNode<T>) node.getRightChild();
            if (rightCh == null) return;

            if (rightCh.getBalanceFactor() == 1) {
                // RL
                super.rightRotation(rightCh);
                updateHeight(rightCh);
            }

            super.leftRotation(node);
        }

        // Ľavý ťažký
        else if (bf == 2) {
            AvlNode<T> leftCh = (AvlNode<T>) node.getLeftChild();
            if (leftCh == null) return;
            if (leftCh.getBalanceFactor() == -1) {
                // LR
                super.leftRotation(leftCh);
                updateHeight(leftCh);
            }

            super.rightRotation(node);
        }


        updateHeight(node);
        if (node.getParent() != null) {
            updateHeight((AvlNode<T>) node.getParent());
        }

        if (node.getParent() == null)
            root = node;

    }


    protected void updateHeight(AvlNode<T> n) {
        if (n == null) return;
        int hl = ((AvlNode<T>) n.getLeftChild() == null) ? 0 : ((AvlNode<T>) n.getLeftChild()).getHeight();
        int hr = ((AvlNode<T>) n.getRightChild() == null) ? 0 : ((AvlNode<T>) n.getRightChild()).getHeight();
        n.setHeight(Math.max(hl, hr) + 1);
    }


}
