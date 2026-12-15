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
  private PDFAnalyzerNode first;
  private PDFAnalyzerNode second;
  private PDFAnalyzerNode third;
  
    /**  
    * Method Name: insert
    * Description: calls insert opearation
    * 
    * param: key 
    */
    public void insert(String key) {
        root = insert(root, key, null);
        if(root != null) {
            root.setParent(null);
        }
    }
  
      /**  
    * Method Name: delete
    * Description: calls the delete opeation
    * 
    * param: key
    */
    public void delete(String key) {
        root = delete(root, key);
        if(root != null) {
            root.setParent(null);
        }
    }
  
    /**  
    * Method Name: search
    * Description: calls the search method
    * 
    * param: key
    */
    public boolean search(String key) {
        return search(root, key) != null;
    }
  
    /**  
    * Method Name: inorder
    * Description: call the inorder opeation
    * 
    * param: none
    */
    public void inorder() {
        inorder(root);
    }
  
    /**  
    * Method Name: insert
    * Description: inserts a new node
    * 
    * param: node, key, parent
    * return: newnode or node
    */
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
  
    /**  
    * Method Name: search
    * Description: searches for a node
    * 
    * param: node, key
    * return: node and key
    */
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
            return search(node.getRight(), key);
        }
    }
  
    /**  
    * Method Name: delete
    * Description: remove a node
    * 
    * param: node, key 
    * return: node
    */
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
                return temp;
            }
            PDFAnalyzerNode successor = minValueNode(node.getRight());
            node.setKey(successor.getKey());
            node.setCount(successor.getCount());
            node.setRight(delete(node.getRight(), successor.getKey()));

            if(node.getRight() != null) {
                node.getRight().setParent(node);
            }
        }
        return rebalance(node);
    }
  
    /**  
    * Method Name: miniValueNode
    * Description: finds the smallest node to use for deletion
    * 
    * param: node
    * return: current
    */
    private PDFAnalyzerNode minValueNode(PDFAnalyzerNode node) {
        PDFAnalyzerNode current = node;
        while(current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }
  
    /**  
    * Method Name: rebalance
    * Description: rebalance tree when tree changes
    * 
    * param: node 
    * return: node
    */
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
        if(balance < -1 && node.getRight().getBalance() <= 0) {
            return rotateLeft(node);
        }
        if(balance < -1 && node.getRight().getBalance() > 0) {
            node.setRight(rotateRight(node.getRight()));

            return rotateLeft(node);
        }
        return node;
    }
  
    /**  
    * Method Name: rotateRight
    * Description: rotate the left subtree
    * 
    * param: y
    * return: x
    */
    private PDFAnalyzerNode rotateRight(PDFAnalyzerNode y) {
        PDFAnalyzerNode oldParent = y.getParent();
        PDFAnalyzerNode x = y.getLeft();
        PDFAnalyzerNode T2 = x.getRight();

        x.setRight(y);
        y.setLeft(T2);

        x.setParent(oldParent);
        y.setParent(x);

        if(T2 != null) {
          T2.setParent(y);
        }

        y.updateHeight();
        x.updateHeight();

        return x;
    }
  
    /**  
    * Method Name: rotateLeft
    * Description: rotate the right subtree
    * 
    * param: x
    * return: y
    */
    private PDFAnalyzerNode rotateLeft(PDFAnalyzerNode x) {
        PDFAnalyzerNode oldParent = x.getParent();
        PDFAnalyzerNode y = x.getRight();
        PDFAnalyzerNode T2 = y.getLeft();

        y.setLeft(x);
        x.setRight(T2);

        y.setParent(oldParent);
        x.setParent(y);

        if(T2 != null) {
          T2.setParent(x);
        }
      
        x.updateHeight();
        y.updateHeight();

        return y;
    }
  
    /**  
    * Method Name: inorder
    * Description: sorts the word list alphabetically
    * 
    * param: node
    */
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
  
    /**  
    * Method Name: findTopThree
    * Description: find the three most frequent words
    * 
    * param: node
    */
    private void findTopThree(PDFAnalyzerNode node) {

        if(node == null) {
            return;
        }
        findTopThree(node.getLeft());

        int frequency = node.getCount();

        if(first == null || frequency > first.getCount()) {
            third = second;
            second = first;
            first = node;
        }
        else if(second == null || frequency > second.getCount()) {
            third = second;
            second = node;
        }
        else if(third == null || frequency > third.getCount()) {
            third = node;
        }
        findTopThree(node.getRight());
    }
  
    /**  
    * Method Name: reportTopThreeFrequentWords
    * Description: display the top three words
    * 
    * param: none
    */
    public void reportTopThreeFrequentWords() {
        first = null;
        second = null;
        third = null;

        findTopThree(root);

        System.out.println("Top Three Frequent Words:");

        if (first != null) {
            System.out.println("1. " + first.getKey() +
                    " (" + first.getCount() + ")");
        }

        if (second != null) {
            System.out.println("2. " + second.getKey() +
                    " (" + second.getCount() + ")");
        }

        if (third != null) {
            System.out.println("3. " + third.getKey() +
                    " (" + third.getCount() + ")");
        }
    }

}
