package com.oliver.library.tree;

public class BstNode<T extends Comparable<T>> {

    private BstNode<T> parent;
    private BstNode<T> leftChild;
    private BstNode<T> rightChild;
    private T data;

    public BstNode(T data) {
        this.data = data;
    }

    public void setParent(BstNode<T> parent) {
        this.parent = parent;
    }

    public void setLeftChild(BstNode<T> leftChild) {
        this.leftChild = leftChild;
    }

    public void setRightChild(BstNode<T> rightChild) {
        this.rightChild = rightChild;
    }

    public BstNode<T> getParent() {
        return parent;
    }

    public BstNode<T> getLeftChild() {
        return leftChild;
    }

    public BstNode<T> getRightChild() {
        return rightChild;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public boolean isLeftSon() {
        return parent != null && parent.getLeftChild() == this;
    }

    public boolean isRightSon() {
        return parent != null && parent.getRightChild() == this;
    }

    /*public void setValue(BstData<T> value) {
        this.value = value;
    }*/
}
