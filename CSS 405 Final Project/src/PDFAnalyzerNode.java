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
* Description: Base node
* 
* param: nodeKey 
* return: null 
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
* Description: Balance the right and left height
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
    * return: null 
    */
    
    public void setKey(String newKey) {
        key = newKey;
    }
    public int getHeight() {
        return height;
    }
    public int getCount() {
        return count;
    }
    public void incrementCount() {
        count++;
    }
    public void setParent(PDFAnalyzerNode newParent) {
        parent = newParent;
    }
    public PDFAnalyzerNode getParent() {
        return parent;
    }
    public PDFAnalyzerNode getLeft() {
        return left;
    }
    public void setLeft(PDFAnalyzerNode newLeftChild) {
        left = newLeftChild;
        if(left != null) {
            left.parent = this;
        }
        updateHeight();
    }
    public PDFAnalyzerNode getRight() {
        return right;
    }
    public void setRight(PDFAnalyzerNode newRightChild) {
        right = newRightChild;
        if(right != null) {
            right.parent = this;
        }
        updateHeight();
    }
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

