package org.saijava;

import org.saijava.TreeNode;

import java.util.ArrayList;

public class BinarySearchTree
{
    public static void main(String args[])
    {
//        int[] nm = new int[]{3,9,20,0,0,15,7};
        ;
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(3);
        al.add(9);
        al.add(20);
        al.add(null);
        al.add(null);
        al.add(15);
        al.add(7);
        TreeNode tnr  = new TreeNode();
        TreeNode tnl  = new TreeNode();
        TreeNode tn = new TreeNode(3,tnl,tnr);

        TreeNode tn1 = new TreeNode();
        for(int i=0; i<al.size();i++)
        {
            if(tn.val == 0 ) {
                tn.val=al.get(i);
                tn.left=new TreeNode();
                tn.right=new TreeNode();
                continue;
            }
            else if(tn.val < i) {
                if(al.get(i)== null)
                {
//                    tn.left.val = null;
                }
                else {
                    tn.left.val = al.get(i);
                }
               continue;
            }
            else if(tn.val>i) {
                if(al.get(i)== null) {
//                    tn.right.val = null;
                }
                else{
                    tn.right.val= al.get(i);
                }
            }
        }
//        tn1= searchBST(tn,3);
//        System.out.println(tn1.val+""+tn1.right.val+""+tn1.left.val);
        //Tree inorder Traversal
        int depth=Inorder(tn1);
        System.out.println(depth);

    }

    public static TreeNode searchBST(TreeNode root, int val)
    {
            if((root.left == null) || (root.right == null))
            {
                return null;
            }
            if(root.val == val)

            {
                return root;
            }

            else if(root.val < val)
            {
                searchBST(root.right,val);
            }

            else if(root.val > val)
            {
                searchBST(root.left,val);
            }

            return root;
    }

    public static int Inorder(TreeNode root)
    {
    //            TreeNode tn2 = new TreeNode();
    //           do {
    //               if (root != null)
    //               {
    //                   System.out.println(root.val);
    //                   if (root.left != null) {
    //                       System.out.println(root.left.val);
    //                       root = root.left;
    //                   } else if (root.right != null) {
    //                       System.out.println(root.right.val);
    //                       root = root.right;
    //                   }
    //               }else{
    //                   break;
    //               }
    //           }while(root != null);
    //            if(root.left!=null) {
    //                Inorder(root.left);
    //            }
    //           System.out.println(root.val);
    //            if(root.right!=null) {
    //                Inorder(root.right);
        int depth=1;
        int returneddepth =0;
        if(root.left == null || root.right == null)
        {
            return 0;
        }
        if(root.left != null)
        {
            returneddepth = Inorder(root.left);
        }
        if(root.right != null)
        {
            returneddepth = Inorder(root.right);
        }
        return depth+returneddepth+1;
    }
}


