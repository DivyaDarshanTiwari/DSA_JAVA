package Stack;
import java.util.*;
public class infix_postfix {
    public static int compare(char c){
        switch (c) {
            case '+':
            case '-': 
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
    return -1;
    }
    public static String postFixer(String str){
        Stack<Character> stack = new Stack<>();
        int length = str.length();
        String res = "";
        for(int i=0;i<length;i++){
            char ch = str.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                res += ch;
            }else if(ch==')'){
                    while (!stack.empty() && stack.peek() != '(') {
                        res += stack.pop();
                    }
                    stack.pop();
            }else{
                    if(stack.empty() || ch == '('){
                        stack.push(ch);
                    }else if(compare(ch)<= compare(stack.peek()) ){
                        while (!stack.empty() && compare(ch)<= compare(stack.peek()) ) {
                            res +=stack.pop();
                        }
                        stack.push(ch);
                    }else{
                        stack.push(ch);
                    }
            }
        }
        while (!stack.isEmpty()) {
      if (stack.peek() == '(')
        return "Invalid Expression";
      res += stack.pop();
    }
        return res;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String ans = postFixer(str);
        System.out.println(ans);
        sc.close();
    }
}
