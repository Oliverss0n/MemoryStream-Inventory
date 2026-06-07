package com.oliver.library.tree;

public class AvlNode<T extends Comparable<T>> extends BstNode<T> {

    //bf = hl - hr

    private int height;
    public AvlNode(T data)
    {
        super(data);
        this.height = 1;
    }


    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int leftChildHeight() {
        if(this.getLeftChild() != null) {
            return ((AvlNode<T>)this.getLeftChild()).getHeight();
        }
        return 0;
    }

    public int rightChildHeight() {
        if(this.getRightChild() != null) {
            return ((AvlNode<T>)this.getRightChild()).getHeight();
        }
        return 0;
    }


    public int getBalanceFactor() {
        return this.leftChildHeight() - this.rightChildHeight();
    }







}
