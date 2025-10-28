package org.saijava;

import java.util.Collections.*;


public class ReverseString {
    public static void main() {

        String s="";
//        Char
//        s= reverseString()


    }

    public static void reverseString(char[] s) {
        String s1="";
        // for(int i=s.length-1;i>=0;i--)
        // {
        //     s1=s1+s[i];
        // }
        s1=s1+recurseString(s,s.length-1);
        System.out.println(s1);

    }
    public static String recurseString(char[] s, int i)
    {
        String s1="";
        if(i<0)
        {
            return s1;
        }
        return s[i]+recurseString(s,--i);
    }
}

