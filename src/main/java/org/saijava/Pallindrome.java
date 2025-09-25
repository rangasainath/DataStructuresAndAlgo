package org.saijava;

import java.util.*;

public class Pallindrome {



        public boolean isPalindrome(String s)
        {
            List<String> S = new ArrayList<String>();
            StringBuilder sb = new StringBuilder(s);
            for(int i=0; i<s.length(); i++)
            {
                if(!Character.isLetterOrDigit(s.charAt(i))){
                    i++;
                }
                else{
                    S.add(Character.toString(s.charAt(i)));
                }

            }

            for(int i=0; i < S.size();i++)
            {

                S.set(i,S.get(i).toLowerCase(Locale.ENGLISH));
                // = (ch >= "A" && ch <= "Z" ? (String) (ch + "a" - "A") : ch);

            }

            //     int slength = s.length();
            // char[]  S =  s.toCharArray();
//            String[] splitarray= s.split("");
//            List<String> S1 = new ArrayList<String>(Arrays.asList(splitarray));

            // S= s.stream().collect(collectors.toList());

            //     System.out.println("sb"+sb);
            //     char[] chararr= new char[slength];
            //     boolean flag = true;

//            for(int i=0; i<S.size(); i++)
//            {
////                ((S.get(i) >= "A" && S.get(i)<="Z") || (S.get(i) >= "a" && S.get(i)<= "z")
//                if(!Character.isLetterOrDigit(S.get(i));
//                {
//
//                    i++;
//                }
//                else{
//                    S.add(S.get(i));
//                }
//            }



            //    for(int i=0;i<sb.length();i++)
            //     {

            //           if(chararr[i]==sb[i])
            //           {
            //             flag = false;
            //           }
            //     }
            int i=0;
            int j=s.length()-1;
            boolean result = true;
            while(i != j)
            {
                if(S.indexOf(i) == S.indexOf(i))
                {
                    i++;
                    j--;
                }
                if(S.indexOf(i) != S.indexOf(i))
                {
                    result=false;
                }
            }
            return result;
        }

}
