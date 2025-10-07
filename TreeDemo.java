//stack library cuz recursion is for cowards
import java.util.Stack;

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
    * @param root the root node of the tree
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
    * It uses a stack to keep track of visited nodes.
    * It prints out the traversal result as a string of nodes enclosed in brackets.
    * @param root the root node of the tree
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

      //push root node
      stack.push(root);
      while(!stack.isEmpty()){
         temp = stack.pop();

         //if temp is not null push its left child to the stack
         if(temp != null) {
            stack.push(temp);
            stack.push(temp.left);
         //if temp is null pop the stack and process the current node and push its right child
         } else if(!stack.isEmpty() &&stack.peek() != null) {
            temp = stack.pop();
            result += "[" + temp.value + "] ";
            stack.push(temp.right);
         }
      }

      //print the result
      IO.println(result);
   }
   
   
   

   /**
    * This method performs a post-order traversal of the tree.
    * It traverses the tree in the order of left, right, root.
    * It uses a stack to keep track of visited nodes.
    * It prints out the traversal result as a string of nodes enclosed in brackets.
    * @param root the root node of the tree
    */
   public void postOrderTraversal(Node root){
      //post order is left right root
      
      //return if the root is null
      if(root == null){
         IO.println("Tree is empty");
         return;
      }

      //this string will hold the traversal result
      String result = "";

      //temp node for traversal
      Node temp = root;
      //parent used to check if we have visited the right child
      Node parent = null;

      //stack for storing nodes
      Stack<Node> stack = new Stack<Node>();

      //push root node
      while(temp != null || !stack.isEmpty()) {
         //to the left to the left to the left to the left
         if(temp != null) {
            stack.push(temp);
            temp = temp.left;
         //now kick now kick now kick now kick
         } else if(temp == null && !stack.isEmpty() && stack.peek() != null) {
            //check if we have visted the right child
            if(stack.peek().right == null || stack.peek().right == parent) {
               //we have so we can process the child
               temp = stack.pop();
               result += "[" + temp.value + "] ";
               //update the parent
               parent = temp;
               temp = null;
            //to the right to the right to the right
            } else if(stack.peek().right != null) {
               temp = stack.peek().right;
            }
         }
      }

      //print the result
      IO.println(result);
   }
   
   
   

   /**
    * This method performs a pre-order traversal of the tree.
    * It traverses the tree in the order of root, left, right.
    * It uses a stack to keep track of visited nodes.
    * It takes in a root node and a key, and returns true if the key is found in the tree.
    * It returns false otherwise.
    * @param root the root node of the tree
    * @param key the key to search for
    * @return true if the key is found in the tree, false otherwise
    */
   public boolean find(Node root, int key){
      //preorder traversal to find the key
      if(root == null){
         return false;
      }

      //temp traversal node
      Node temp = null;

      //stack for storing nodes
      Stack<Node> stack = new Stack<Node>();

      //push root node
      stack.push(root);
      while(!stack.isEmpty()) {
         temp = stack.pop();
         if(temp.value == key){
            return true;
         }

         //push left and right ez style
         if(temp.right != null) {
            stack.push(temp.right);
         }

         if(temp.left != null) {
            stack.push(temp.left);
         }
      }

      return false;
   }
   
   
   


   /**
    * This method finds the minimum value in the tree.
    * It performs a preorder traversal of the tree to find the node with the smallest value.
    * If the tree is empty, it returns Integer.MIN_VALUE.
    * @param root the root node of the tree
    * @return the minimum value in the tree
    */
   public int getMin(Node root){
      //go all the way to the left and thats our minimum value
      if(root == null){
         return Integer.MIN_VALUE;
      }

      //temp traversal node
      Node temp = root;

      while(temp.left != null) {
         temp = temp.left;
      }

      return temp.value;
   }
  
  
  
   
   /**
    * This method finds the maximum value in the tree.
    * It performs a preorder traversal of the tree to find the node with the largest value.
    * If the tree is empty, it returns Integer.MIN_VALUE.
    * @param root the root node of the tree
    * @return the maximum value in the tree
    */
   public int getMax(Node root){
      //go all the way to the right
      if(root == null){
         return Integer.MIN_VALUE;
      }

      //temp traversal node
      Node temp = root;

      while(temp.right != null){
         temp = temp.right;
      }
      return temp.value;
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

      IO.print("post-order:   ");
      t1.postOrderTraversal(t1.root);   
      IO.println();

      if(t1.find(t1.root, 18)){
         IO.println("18 is in the tree");
      }else{
         IO.println("18 is not in the tree");
      }

      IO.println();

      if(t1.find(t1.root, -1)){
         IO.println("-1 is in the tree");
      }else{
         IO.println("-1 is not in the tree");
      }

      IO.println();

      IO.println("The minimum value of the tree is: " + t1.getMin(t1.root));

      IO.println();

      IO.println("The maximum value of the tree is: " + t1.getMax(t1.root));
   }  
}