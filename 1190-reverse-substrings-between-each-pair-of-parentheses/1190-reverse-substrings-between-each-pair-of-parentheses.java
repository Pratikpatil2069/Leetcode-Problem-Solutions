class Solution {
    public String reverseParentheses(String s) {
        Stack<Integer>stack=new Stack<>();
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='('){
                stack.push(i);
            }else if(sb.charAt(i)==')'){
                int ind=stack.pop();
                StringBuilder subStr=new StringBuilder(sb.substring(ind+1,i));
                subStr.reverse();
                sb.replace(ind+1,i,subStr.toString());
            }
        }
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='(' || sb.charAt(i)==')'){
                sb.deleteCharAt(i);
                i--;
            }
        }
        return sb.toString();
    }
}