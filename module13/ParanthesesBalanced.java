package module13;

import java.util.Stack;

public class ParanthesesBalanced {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        for (char c:s.toCharArray()){
            if(c=='(' || c=='{' || c=='['){
                stack.push(c);
            }
            else{
                if(stack.isEmpty()) return false;
                char top=stack.pop();
                if(c==')'&& top!='(') return false;
                if(c=='}'&& top!='{') return false;
                if(c==']'&& top!='[') return false;
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        ParanthesesBalanced sol=new ParanthesesBalanced();
        System.out.println(sol.isValid("{}"));
    }
}
