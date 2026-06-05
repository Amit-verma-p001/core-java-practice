package basics;
public class BinaryTrees {
    // node of tree
    static class Node{
        int data ;
        Node left;
        Node right ;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }

// binarytree
 static class buildbinary {
 static  int index = -1;
public static Node bulidtree(int nodes[]){
    if (nodes[index]==-1) {
        return null;

    }
    Node newnode = new Node(nodes[index]);
    newnode.left =  bulidtree(nodes);
    newnode.right = bulidtree(nodes);
    return newnode;
}


 }
public static void main(String[]args){
int nodesbinaryTree[]={1,2,3,4,5,-1,-1,-1,-1,-1,6,7,-1,-1,8,-1,-1};
buildbinary binTree = new buildbinary();
Node node = binTree.bulidtree(nodesbinaryTree);
}

}
}