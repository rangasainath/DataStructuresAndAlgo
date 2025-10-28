package org.saijava;

public class validateBinarySearchTree {

    public static void main(String args[])
    {
        boolean isvalid = true;
        TreeNode  tn = new TreeNode();
//        isvalid= recusreforisValidBST();
    }

    public static  boolean recurseforisValidBST(TreeNode root,int low,int high)
    {
 //code done by me for validating binary search tree passed 6/86 cases.
//        boolean flagl=true;
//        boolean flagr= true;
//        boolean flagf=true;
//        if(root == null)
//        {
//            return true;
//        }
//        if(root!=null)
//        {
//            if(root.left!=null)
//            {
//                if(root.left.val<root.val)
//                {
//                    if(low<root.right.val && low< root.left.val)
//                    {
//                        low=root.left.val;
//                        high=root.right.val;
//                        flagl=recurseforisValidBST(root.left,low,high);
//                    }
//                    else{
//                        flagl=false;
//                    }
//                }
//                else
//                {
//                    flagl=false;
//                }
//            }
//
//            if(root.right!=null)
//            {
//                if(root.right.val>root.val)
//                {
//                    if(high>root.right.val && high> root.left.val)
//                    {
//                        low=root.left.val;
//                        high=root.right.val;
//                        flagr=recurseforisValidBST(root.right,low,high);
//                    }
//                    else{
//                        flagl=false;
//                    }
//
//                }
//                else
//                {
//                    flagr=false;
//                }
//            }
//
//
//        }
//        if(flagl == false || flagr == false)
//        {
//            flagf=false;
//        }
//        return flagf;
        return false;
    }
}
