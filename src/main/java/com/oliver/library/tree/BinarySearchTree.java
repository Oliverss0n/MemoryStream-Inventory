package com.oliver.library.tree;

import java.util.ArrayList;
import java.util.*;

public class BinarySearchTree<T extends Comparable<T>>{

    protected BstNode<T> root;

    public BinarySearchTree(BstNode<T> root) {
        this.root = root;
    }

    public BinarySearchTree() {
        this.root = null;
    }

    public BstNode<T> getRoot() {
        return root;
    }


    protected BstNode<T> createNode(T data) {
        return new BstNode<>(data);
    }


    public boolean insert(T data) {
        BstNode<T> newNode = createNode(data);

        if (root == null) {
            root = newNode;
            return true;
        }

        BstNode<T> current = root;
        BstNode<T> parent = null;

        while (current != null) {
            int res = data.compareTo(current.getData());

            if (res < 0) {
                parent = current;
                current = current.getLeftChild();
            } else if (res > 0) {
                parent = current;
                current = current.getRightChild();
            } else {
                return false;
            }
        }

        if (data.compareTo(parent.getData()) < 0) {
            parent.setLeftChild(newNode);
        } else {
            parent.setRightChild(newNode);
        }

        newNode.setParent(parent);
        return true;
    }


    public T find(T data) {
        BstNode<T> current = root;

        while (current != null) {
            int res = data.compareTo(current.getData());
            if (res == 0) {
                return current.getData();
            } else if (res < 0) {
                current = current.getLeftChild();
            } else {
                current = current.getRightChild();
            }
        }

        return null;
    }


    public void delete(T data) {
        BstNode<T> nodeToDelete = findNode(data);
        if (nodeToDelete == null) {
            return;
        }

        BstNode<T> lastParent = null;

        // 0 alebo 1 decko
        if (nodeToDelete.getLeftChild() == null || nodeToDelete.getRightChild() == null) {
            BstNode<T> child = (nodeToDelete.getLeftChild() != null)
                    ? nodeToDelete.getLeftChild()
                    : nodeToDelete.getRightChild();
            BstNode<T> parent = nodeToDelete.getParent();

            if (parent != null) {
                if (parent.getLeftChild() == nodeToDelete) {
                    parent.setLeftChild(child);
                }
                else {
                    parent.setRightChild(child);
                }
            } else {
                root = child; // mazal sa koren
            }

            if (child != null) {
                child.setParent(parent);
            }

            lastParent = parent;
        }

        // 2 deti
        else {
            BstNode<T> successor = nodeToDelete.getRightChild();
            while (successor.getLeftChild() != null) {
                successor = successor.getLeftChild();
            }

            BstNode<T> parentOfSuccessor = successor.getParent();
            BstNode<T> childOfSuccessor = successor.getRightChild();

            if (parentOfSuccessor.getLeftChild() == successor) {
                parentOfSuccessor.setLeftChild(childOfSuccessor);
            }
            else {
                parentOfSuccessor.setRightChild(childOfSuccessor);
            }

            if (childOfSuccessor != null) {
                childOfSuccessor.setParent(parentOfSuccessor);
            }
            nodeToDelete.setData(successor.getData());

            lastParent = parentOfSuccessor;
        }
    }


    protected BstNode<T> findNode(T data) {
        BstNode<T> current = root;
        while (current != null) {
            int res = data.compareTo(current.getData());
            if (res == 0) return current;
            else if (res < 0) current = current.getLeftChild();
            else current = current.getRightChild();
        }
        return null;
    }

    public void rightRotation(BstNode<T> rotateNode) {
        if (rotateNode == null || rotateNode.getLeftChild() == null) {
            return;
        }

        BstNode<T> leftChild = rotateNode.getLeftChild();
        BstNode<T> parent = rotateNode.getParent();

        rotateNode.setLeftChild(leftChild.getRightChild());
        if (leftChild.getRightChild() != null) {
            leftChild.getRightChild().setParent(rotateNode);
        }

        leftChild.setRightChild(rotateNode);
        rotateNode.setParent(leftChild);
        leftChild.setParent(parent);

        if (parent != null) {
            if (parent.getLeftChild() == rotateNode) {
                parent.setLeftChild(leftChild);
            } else {
                parent.setRightChild(leftChild);
            }
        } else {
            this.root = leftChild;
        }

        updateHeight(rotateNode);
        updateHeight(leftChild);
    }



    public void leftRotation(BstNode<T> rotateNode) {
        if (rotateNode == null || rotateNode.getRightChild() == null) {
            return;
        }

        BstNode<T> rightChild = rotateNode.getRightChild();
        BstNode<T> parent = rotateNode.getParent();

        rotateNode.setRightChild(rightChild.getLeftChild());
        if (rightChild.getLeftChild() != null) {
            rightChild.getLeftChild().setParent(rotateNode);
        }

        rightChild.setLeftChild(rotateNode);
        rotateNode.setParent(rightChild);
        rightChild.setParent(parent);

        if (parent != null) {
            if (parent.getLeftChild() == rotateNode) {
                parent.setLeftChild(rightChild);
            } else {
                parent.setRightChild(rightChild);
            }
        } else {
            this.root = rightChild;
        }

        updateHeight(rotateNode);
        updateHeight(rightChild);
    }



    public List<T> inOrderTraversal() {
        List<T> result = new ArrayList<>();
        BstNode<T> current = minNode();

        while (current != null) {
            result.add(current.getData());
            current = successor(current);
        }

        return result;
    }


    public BstNode<T> minNode() {

        if(this.root == null) {
            return null;
        }

        BstNode<T> current = this.root;

        while(current.getLeftChild() != null) {
            current = current.getLeftChild();
        }

        return current;

    }

    //min podstrom
    public BstNode<T> minNode(BstNode<T> node) {
        if(node == null) {
            return null;
        }
        while(node.getLeftChild() != null) {
            node = node.getLeftChild();
        }
        return node;

    }

    public BstNode<T> maxNode() {
        if(this.root == null) {
            return null;
        }
        BstNode<T> current = this.root;

        while(current.getRightChild() != null) {
            current = current.getRightChild();
        }

        return current;

    }

    public BstNode<T> successor(BstNode<T> node) {
        if(node == null) {
            return null;
        }

        if(node.getRightChild() != null) {
            return minNode(node.getRightChild());
        }

        BstNode<T> parent = node.getParent();
        while(parent != null && node == parent.getRightChild()) {
            node = parent;
            parent = parent.getParent();
        }
        return parent;
    }

    public List<T> findInterval(T low, T high) {
        List<T> result = new ArrayList<>();

        if (root == null || low.compareTo(high) > 0)
            return result;

        BstNode<T> node = root;
        BstNode<T> start = null;

        while (node != null) {
            int cmp = node.getData().compareTo(low);
            if (cmp >= 0) {
                start = node;
                node = node.getLeftChild();
            } else {
                node = node.getRightChild();
            }
        }

        if (start == null)
            return result;

        BstNode<T> current = start;
        while (current != null && current.getData().compareTo(high) <= 0) {
            result.add(current.getData());
            current = successor(current);
        }

        return result;
    }


    protected void updateHeight(BstNode<T> n) {}

    public List<T> levelOrderTraversal() {
        List<T> result = new ArrayList<>();
        if (root == null)
            return result;

        Queue<BstNode<T>> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            BstNode<T> current = queue.poll();
            result.add(current.getData());

            if (current.getLeftChild() != null)
                queue.add(current.getLeftChild());
            if (current.getRightChild() != null)
                queue.add(current.getRightChild());
        }

        return result;
    }



}
