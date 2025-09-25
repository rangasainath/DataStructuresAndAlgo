package org.saijava;

import java.util.Stack;
import java.util.*;

public class ValidParenthesis{
    public boolean isValid(String s)
        {
            char[] sym = new char[s.length()];
            Stack<Character> open = new Stack<Character>();
            Stack<Character> close =new  Stack<Character>();
            int flag=0;
            sym= s.toCharArray();
            System.out.println(sym);
            for(char c: sym)
            {
                if(c == '(' || c =='{' || c=='[')
                {
                    open.push(c);
                }
                if(c ==')'|| c =='}' || c== ']')
                {
                    close.push(c);
                    System.out.println(open+"  "+close);
                    if( (open.peek() == '(' && close.peek()==')') || (open.peek()=='{' && close.peek()=='}') || (open.peek()=='[' && close.peek()==']') )
                    {
                        open.pop();
                        close.pop();
                    }
                    else
                    {
                        flag=1;
                        return false;
                    }
                }

            }
            if(flag == 0)
            {
                return true;
            }
            return true;
        }
}
