public class PDFAnalyzerNode {
    private String key;
    private int count;
    private PDFAnalyzerNode parent;
    private PDFAnalyzerNode left;
    private PDFAnalyzerNode right;
    private int height;

    public PDFAnalyzerNode (String nodeKey) {
        this.key = nodeKey;
        this.parent = null;
        this.left = null;
        this.right = null;
        this.height = 0;
        this.count = 1;
    }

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
    public String getKey() {
        return key;
    }
    public void setKey(String newKey) {
        key = newKey;
    }
    public int getHeight() {
        return height;
    }

    public void setCount(int count) {
        this.count = count;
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
            leftHeight = left.height;
        }
        int rightHeight = -1;
        if(right != null) {
            rightHeight = right.height;
        }
        height = Math.max(leftHeight, rightHeight) + 1;
    }
}
