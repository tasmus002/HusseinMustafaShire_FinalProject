/* 
* I certify that the Java code I am submitting is all my own work. 
* None of the code is copied from any source or any person.  
* I did not use AI to generate the code for my program. 
* Signed: Amal Shire 
* Date: 12/15/2026 
*/ 
/** 
* author Amal Shire
* Date: 12/15/2026 
* Class: CSS405 
* Assignment: Group Project  
* File Name: PDFAnalyzerTree.java 
* Description:  Set up the tree and operations
* 
* References: GeeksforGeeks, Assignment 4
*/ 
public class PDFAnalyzerTree {
  private PDFAnalyzerNode root;

    private void insert(String key) {
        root = insert(root, key, null);
        if(root != null) {
            root.setParent(null);
        }
    }
    public void delete(String key) {
        root = delete(root, key);
        if(root != null) {
            root.setParent(null);
        }
    }
    public boolean search(String key) {
        return search(root, key) != null;
    }
    public void inorder() {
        inorder(root);
    }
    private PDFAnalyzerNode insert(PDFAnalyzerNode node, String key, PDFAnalyzerNode parent) {
        if(node == null) {
            PDFAnalyzerNode newNode = new PDFAnalyzerNode(key);
            newNode.setParent(parent);
            return newNode;
        }
        int compareKey = key.compareTo(node.getKey());

        if(compareKey < 0) {
            node.setLeft(insert(node.getLeft(), key, node));
        }
        else if(compareKey > 0) {
            node.setRight(insert(node.getRight(), key, node));
        }
        else {
            node.incrementCount();
            return node;
        }
        return rebalance(node);
    }
    private PDFAnalyzerNode search(PDFAnalyzerNode node, String key) {
        if(node == null) {
            return null;
        }
        int compareKey = key.compareTo(node.getKey());

        if(compareKey == 0) {
            return node;
        }
        else if(compareKey < 0) {
            return search(node.getLeft(), key);
        }
        else {
            return search(node.getLeft(), key);
        }
    }
    private PDFAnalyzerNode delete(PDFAnalyzerNode node, String key) {
        if(node == null) {
            return null;
        }
        int compareKey = key.compareTo(node.getKey());

        if(compareKey < 0) {
            node.setLeft(delete(node.getLeft(), key));
            if(node.getLeft() != null) {
                node.getLeft().setParent(node);
            }
        }
        else if(compareKey > 0) {
            node.setRight(delete(node.getRight(), key));
            if(node.getRight() != null) {
                node.getRight().setParent(node);
            }
        }
        else {
            if(node.getLeft() == null || node.getRight() == null) {
                PDFAnalyzerNode temp;
                if(node.getLeft() != null) {
                    temp = node.getLeft();
                }
                else {
                    temp = node.getRight();
                }
                if(temp == null) {
                    return null;
                }
                if(temp != null) {
                    temp.setParent((node.getParent()));
                }
                temp.setParent(node.getParent());
                return temp;
            }
            PDFAnalyzerNode successor = minValueNode(node.getRight());
            node.setKey(successor.getKey());
            node.setRight(delete(node.getRight(), successor.getKey()));

            if(node.getRight() != null) {
                node.getRight().setParent(node);
            }
        }
        return rebalance(node);
    }
    private PDFAnalyzerNode minValueNode(PDFAnalyzerNode node) {
        PDFAnalyzerNode current = node;
        while(current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }
    private PDFAnalyzerNode rebalance(PDFAnalyzerNode node) {
        node.updateHeight();
        int balance = node.getBalance();

        if(balance > 1 && node.getLeft().getBalance() >= 0) {
            return rotateRight(node);
        }
        if(balance > 1 && node.getLeft().getBalance() < 0) {
            node.setLeft(rotateLeft(node.getLeft()));
            return rotateRight(node);
        }
        if(balance < -1 && node.getRight().getBalance() > 0) {
            return rotateLeft(node);
        }
        if(balance < -1 && node.getRight().getBalance() > 0) {
            node.setRight(rotateRight(node.getRight()));

            return rotateLeft(node);
        }
        return node;
    }
    private PDFAnalyzerNode rotateRight(PDFAnalyzerNode y) {
        PDFAnalyzerNode oldParent = y.getParent();
        PDFAnalyzerNode x = y.getLeft();
        PDFAnalyzerNode T2 = x.getRight();

        x.setRight(y);
        y.setLeft(T2);

        x.setParent(oldParent);
        y.setParent(x);

        y.updateHeight();
        x.updateHeight();

        return x;
    }
    private PDFAnalyzerNode rotateLeft(PDFAnalyzerNode x) {
        PDFAnalyzerNode oldParent = x.getParent();
        PDFAnalyzerNode y = x.getRight();
        PDFAnalyzerNode T2 = y.getLeft();

        y.setLeft(x);
        x.setRight(y);

        y.setParent(oldParent);
        x.setParent(y);

        x.updateHeight();
        y.updateHeight();

        return y;
    }
    private void inorder(PDFAnalyzerNode node) {
        if(node == null) {
            return;
        }
        inorder(node.getLeft());

        System.out.println(
                node.getKey() + ":" + node.getCount()
        );
        inorder(node.getRight());
    }

}
