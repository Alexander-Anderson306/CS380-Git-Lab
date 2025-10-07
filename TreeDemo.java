//stack library cuz recursion is for cowards
import java.util.Stack;
import java.util.HashMap;

class Node{
   int value;
   Node left, right;
   
   public Node(int value){
      this.value = value;
      left = null;
      right = null;
   }

}

class BinarySearchTree{

   Node root;
   
   
   /*
   recursive insert method
   */
   public Node insert(Node root, int value){
      //base case
      if(root == null){
         root = new Node(value);
         return root;
      }
      
      //recursive step
      if(value < root.value){
         root.left = insert(root.left, value); 
      }else{
         root.right = insert(root.right, value);
      }
      
      return root;
   }
   
   
   

   /**
    * This method performs a pre-order traversal of the tree.
    * It traverses the tree in the order of root, left, right.
    * It uses a stack to keep track of visited nodes.
    * It prints out the traversal result as a string of nodes enclosed in brackets.
    */
   public void preOrderTraversal(Node root){
      //pre order is root, left, right

      //return if the root is null
      if(root == null){
         IO.println("Tree is empty");
         return;
      }

      //string for holding the traversal result
      String result = "";

      //temp node for traversal
      Node temp = null;

      //stack for storing nodes
      Stack<Node> stack = new Stack<Node>();

      //push root node
      stack.push(root);
      while(!stack.isEmpty()) {
         temp = stack.pop();
         //process current node
         result += "[" + temp.value + "] ";
         //push left and right ez
         if(temp.right != null) {
            stack.push(temp.right);
         }
         if(temp.left != null) {
            stack.push(temp.left);
         }
      }

      //print the result
      IO.println(result);
   }

   
   

   /**
    * This method performs an in-order traversal of the tree.
    * It traverses the tree in the order of left, root, right.
    * It uses a stack and a hashmap to keep track of visited nodes.
    * It prints out the traversal result as a string of nodes enclosed in brackets.
    */
   public void inOrderTraversal(Node root){
      //in order is left, root, right
      
      //return if the root is null
      if(root == null){
         IO.println("Tree is empty");
         return;
      }

      //this string will hold the traversal result
      String result = "";

      //temp node for traversal
      Node temp = null;

      //stack for storing nodes
      Stack<Node> stack = new Stack<Node>();

      //hashmap for storing visited nodes
      HashMap<Node, Boolean> visited = new HashMap<Node, Boolean>();

      //push root node
      stack.push(root);
      while(!stack.isEmpty()){
         temp = stack.pop();
         
         //if the current node has no children add it to the result and mark it as visited
         if(temp.left == null && temp.right == null){
            result += "[" + temp.value + "] ";
            visited.put(temp, true);
         //if the current nodes left child has been visited, add it to the result and mark it as visited
         } else if(temp.left != null && visited.get(temp.left) != null){
            result += "[" + temp.value + "] ";
            visited.put(temp, true);
            //if the current node has a right node push it
            if(temp.right != null) {
               stack.push(temp.right);
            }
         //this case is when the current nodes left child has not been visited
         } else if(temp.left != null){
            stack.push(temp);
            stack.push(temp.left);
         //this last case is when the current node has a right node, process the current node, then push the right node
         } else {
            result += "[" + temp.value + "] ";
            visited.put(temp, true);
            stack.push(temp.right);
         }
      }

      //print the result
      IO.println(result);
   }
   
   
   
   /*
   post-order traversal
   */
   public void postOrderTraversal(Node root){
      //implement me
   }
   
   
   
   /*
   a method to find the node in the tree
   with a specific value
   */
   public boolean find(Node root, int key){
	  //implement me
      return false;           
   }
   
   
   
   /*
   a method to find the node in the tree
   with a smallest key
   */
   public int getMin(Node root){
      //implement me
      return 0;
   }
  
  
  
   /*
   a method to find the node in the tree
   with a largest key
   */
   public int getMax(Node root){
	  //implement me
     return 0;
   }
   
   
   
   /*
   this method will not compile until getMax
   is implemented
   */
   public Node delete(Node root, int key){
      
      if(root == null){
         return root;
      }else if(key < root.value){
         root.left = delete(root.left, key);
      }else if(key > root.value){
         root.right = delete(root.right, key);
      }else{
         //node has been found
         if(root.left==null && root.right==null){
            //case #1: leaf node
            root = null;
         }else if(root.right == null){
            //case #2 : only left child
            root = root.left;
         }else if(root.left == null){
            //case #2 : only right child
            root = root.right;
         }else{
            //case #3 : 2 children
            root.value = getMax(root.left);
            root.left = delete(root.left, root.value);
         }
      }
      return root;  
   }
   
   
   
}



public class TreeDemo{
   public static void main(String[] args){
      BinarySearchTree t1  = new BinarySearchTree();
      t1.root = t1.insert(t1.root, 24);
      t1.root = t1.insert(t1.root, 80);
      t1.root = t1.insert(t1. root, 18);
      t1.root = t1.insert(t1.root, 9);
      t1.root = t1.insert(t1.root, 90);
      t1.root =t1.insert(t1.root, 22);

      IO.print("pre-order:   ");
      t1.preOrderTraversal(t1.root);
            
      IO.print("in-order :   ");
      t1.inOrderTraversal(t1.root);
      IO.println();
           
      
   }  
}