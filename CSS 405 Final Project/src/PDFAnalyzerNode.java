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
* File Name: PDFAnalyzerNode.java 
* Description:  Set up the nodes for the tree
* 
* References: GeeksforGeeks, Assignment 4
*/ 

public class PDFAnalyzerNode {
    private String key;
    private int count;
    private PDFAnalyzerNode parent;
    private PDFAnalyzerNode left;
    private PDFAnalyzerNode right;
    private int height;
/**  
* Method Name: PDFAnaylzerNode
* Description: Base method/node
* 
* param: nodeKey 
*/
    public PDFAnalyzerNode (String nodeKey) {
        this.key = nodeKey;
        this.parent = null;
        this.left = null;
        this.right = null;
        this.height = 0;
        this.count = 1;
    }
    
/**  
* Method Name: getBalance
* Description: get the balance of a tree
* 
* param: none 
* return: balance by subtracting right and left height
*/
    public int getBalance() {
        int leftHeight = -1;
        if(left != null) {
            leftHeight = left.height;
        }
        int rightHeight = -1;
        if(right != null) {
            rightHeight = right.height;
        }
        return leftHeight - rightHeight;
    }
        /**  
    * Method Name: getKey
    * Description: get the key of the node
    * 
    * param: none 
    * return: key
    */
    
    public String getKey() {
        return key;
    }
    
        /**  
    * Method Name: setKey
    * Description: set the key for the node
    * 
    * param: newKey 
    */
    public void setKey(String newKey) {
        key = newKey;
    }
    
    /**  
    * Method Name: getHeight
    * Description: get the height of the tree
    * 
    * param: none
    * return: height
    */
    public int getHeight() {
        return height;
    }
    
    /**  
    * Method Name: getCount
    * Description: get count or frequency of word/node
    * 
    * param: none
    * return: count
    */
    public int getCount() {
        return count;
    }
    
     /**  
    * Method Name: setCount
    * Description: set the Count
    * 
    * param: count
    */
    public void setCount(int count) {
        this.count = count;
    }
    /**  
    * Method Name: incrementCount
    * Description: adds to the word frequency of word/node
    * 
    * param: none
    * return: count++
    */
    public void incrementCount() {
        count++;
    }
    
    /**  
    * Method Name: setParent
    * Description: set up the parent nodes
    * 
    * param: newParent 
    */
    public void setParent(PDFAnalyzerNode newParent) {
        parent = newParent;
    }
    
    /**  
    * Method Name: getParent
    * Description: get the parent nodes
    * 
    * param: none 
    * return: parent
    */
    public PDFAnalyzerNode getParent() {
        return parent;
    }
    
    /**  
    * Method Name: getLeft
    * Description: get the left child node
    * 
    * param: none
    * return: left
    */
    public PDFAnalyzerNode getLeft() {
        return left;
    }
    
    /**  
    * Method Name: setLeft
    * Description: set the left child node
    * 
    * param: newLeftChild
    */
    public void setLeft(PDFAnalyzerNode newLeftChild) {
        left = newLeftChild;
        if(left != null) {
            left.parent = this;
        }
        updateHeight();
    }
    
    /**  
    * Method Name: getRight
    * Description: get the right child node
    * 
    * param: none
    * return: right
    */
    public PDFAnalyzerNode getRight() {
        return right;
    }
    
    /**  
    * Method Name: setRight
    * Description: set the right child node
    * 
    * param: newRightChild
    */
    public void setRight(PDFAnalyzerNode newRightChild) {
        right = newRightChild;
        if(right != null) {
            right.parent = this;
        }
        updateHeight();
    }

    /**  
    * Method Name: updateHeight
    * Description: update the height of tree when nodes are added
    * 
    * param: none
    */
    public void updateHeight() {
        int leftHeight = -1;
        if(left != null) {
            leftHeight = right.height;
        }
        int rightHeight = -1;
        if(right != null) {
            rightHeight = right.height;
        }
        height = Math.max(leftHeight, rightHeight) + 1;
    }
}

