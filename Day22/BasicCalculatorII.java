import java.util.Stack;

class Solution {
    public int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int num=0;
        char op='+'; 
        for (char c:(s+"+").toCharArray()){
            if (c==' '){
                continue;
            }

            if (Character.isDigit(c)){
                num=num*10+(c-'0'); 
            }else{
                if(op=='+'){
                    stack.push(num);
                }
                if(op=='-'){
                    stack.push(-num);
                }
                if(op=='*'){
                    stack.push(stack.pop() * num);
                }
                if(op=='/'){ 
                    stack.push(stack.pop() / num);
                }
                op=c;
                num=0;
            }
        }
        int total=0;
        for (int n:stack) {
            total+=n;
        }
        return total;
    }
}
