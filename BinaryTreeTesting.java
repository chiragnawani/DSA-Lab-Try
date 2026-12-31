// class Node{
//     int data;
//     Node left,right;
//     Node(int data){
//         this.data = data;
//         Node left = right = null;
//     }
// }

// public class BinaryTreeTesting{
//     Node root;
//     Node insertNode(Node root, int data){
//         if(root == null){
//             root = new Node(data);
//         }else if(root.data<data){
//             root.right = insertNode(root.right, data);
//         }else if(root.data>data){
//             root.left = insertNode(root.left, data);
//         }else{
//             return root;
//         }
//         return root;
//     }
//     void insert(int data){
//         root = insertNode(root,data);
//     }
//     Node deleteNode(Node root, int key){
//         if(root == null){
//             return root;
//         }
//         else if(root.data>key){
//             root.left = deleteNode(root.left, key);
//         }else if(root.data<key){
//             root.right = deleteNode(root.right, key);
//         }else{
//             if(root.right == null && root.left == null){
//                 return null;
//             }else if(root.right == null){
//                 return root.left;
//             }else if(root.left == null){
//                 return root.right;
//             }else{
//                 Node successor = findMin(root.right);
//                 root.data = successor.data;
//                 root.right = deleteNode(root.right, root.data);
//             }
//         }
//         return root;
//     }
//     Node findMin(Node root){
//         while(root.left != null){
//             root = root.left;
//         }
//         return root;
//     }
//     void delete(int data){
//         root = deleteNode(root,data);
//     }
//     void inorderTraverse(){
//         inorder(root);
//     }
//     void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         System.out.print(root.data+" ");
//         inorder(root.left);
//         inorder(root.right);
//     }
//     public static void main(String[] args){
//         BinaryTreeTesting b = new BinaryTreeTesting();
//         b.insert(15);
//         b.insert(20);
//         b.insert(10);
//         b.insert(30);
//         b.inorderTraverse();
//         b.delete(15);
//         System.out.println();
//         b.inorderTraverse();
//     }
// }



class Node{
    int data;
    Node left,right;
    int height;
    Node(int data){
        this.data = data;
        Node left = right = null;
        height = 1;
    }
}

public class BinaryTreeTesting{
    Node root;

    Node insertNode(Node root, int data){
        if(root == null){
            root = new Node(data);
        }else if(root.data<data){
            root.right = insertNode(root.right, data);
        }else if(root.data>data){
            root.left = insertNode(root.left, data);
        }else{
            return root;
        }
        root.height = 1 + Math.max(height(root.left),height(root.right));
        int bf = getBalance(root);
        if(bf>1 && data<root.left.data){
            root = rightRotate(root);
        }else if(bf<-1 && data>root.right.data){
            root = leftRotate(root);
        }else if(bf>1 && data>root.left.data){
            root.left = leftRotate(root.left);
            root = rightRotate(root);
        }else if(bf<-1 && data<root.right.data){
            root.right = rightRotate(root.right);
            root = leftRotate(root);
        }else{
            return root;
        }
        return root;
    }
    int height(Node root){
        if(root == null){
            return 0;
        }else{
            return root.height;
        }
    }
    int getBalance(Node root){
        if(root == null){
            return 0;
        }else{
            return height(root.left) - height(root.right);
        }
    }
    Node rightRotate(Node root){
        Node leftChild = root.left;
        Node temp = leftChild.right;

        leftChild.right = root;
        root.left = temp;

        root.height = 1 + Math.max(height(root.left), height(root.right));
        leftChild.height = 1 + Math.max(height(leftChild.left), height(leftChild.right));

        return leftChild;
    }
    Node leftRotate(Node root){
        Node rightChild = root.right;
        Node temp = rightChild.left;

        rightChild.left = root;
        root.right = temp;

        root.height = 1 + Math.max(height(root.left), height(root.right));
        rightChild.height = 1 + Math.max(height(rightChild.left), height(rightChild.right));

        return rightChild;
    }
    void insert(int data){
        root = insertNode(root,data);
    }

    Node deleteNode(Node root, int key){
        if(root == null){
            return root;
        }
        else if(root.data>key){
            root.left = deleteNode(root.left, key);
        }else if(root.data<key){
            root.right = deleteNode(root.right, key);
        }else{
            if(root.right == null && root.left == null){
                return null;
            }else if(root.right == null){
                return root.left;
            }else if(root.left == null){
                return root.right;
            }else{
                Node successor = findMin(root.right);
                root.data = successor.data;
                root.right = deleteNode(root.right, root.data);
            }
        }
        root.height = 1 + Math.max(height(root.left),height(root.right));
        int bf = getBalance(root);
        if(bf>1 && getBalance(root.left)>=1){
            root = rightRotate(root);
        }else if(bf<-1 && getBalance(root.right)<=-1){
            root = leftRotate(root);
        }else if(bf>1 && getBalance(root.left)<=-1){
            root.left = leftRotate(root.left);
            root = rightRotate(root);
        }else if(bf<-1 && getBalance(root.right)>=1){
            root.right = rightRotate(root.right);
            root = leftRotate(root);
        }else{
            return root;
        }
        return root;
    }
    Node findMin(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }
    void delete(int data){
        root = deleteNode(root,data);
    }
    void inorderTraverse(){
        inorder(root);
    }
    void inorder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        inorder(root.left);
        inorder(root.right);
    }
    public static void main(String[] args){
        BinaryTreeTesting b = new BinaryTreeTesting();
        b.insert(15);
        b.insert(20);
        b.insert(25);
        b.insert(30);
        b.inorderTraverse();
        b.delete(15);
        System.out.println();
        b.inorderTraverse();
    }
}