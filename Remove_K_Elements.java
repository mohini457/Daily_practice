import java.util.Stack;

public class Remove_K_Elements {
    public static void main(String[] args) {
        String s="1432219";
        int k=3;
        System.out.print(removeKdigits(s,k));
    }

    public static String removeKdigits(String s, int k){
        Stack<Character> stack=new Stack<>();
        for(char item:s.toCharArray()){
            while(!stack.isEmpty() && k>0 && stack.peek()>item){
                stack.pop();
                k--;
            }
            stack.push(item);
        }
        // if k!=0
        while(k>0 && !stack.isEmpty()){
            stack.pop();
            k--;
        }
        //append the remaining number in stack to the stringbuilder
        StringBuilder sb=new StringBuilder();
        for(char c:stack){
            sb.append(c);
        }

        // remove leading zero
        while(sb.length()>1 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }

        //return the ans
        return sb.length()==0 ? "0" : sb.toString();
    }
}
