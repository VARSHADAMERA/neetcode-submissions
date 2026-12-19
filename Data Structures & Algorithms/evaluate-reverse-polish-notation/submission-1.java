class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();

        for (String val : tokens){
            if(val.equals("+"))
               s.push(s.pop() + s.pop());
            else if(val.equals("-")){
                int a = s.pop();
                int b = s.pop();
                s.push(b-a);
            }
            else if(val.equals("*"))
               s.push(s.pop() * s.pop());
            else if(val.equals("/")){
                int a = s.pop();
                int b = s.pop();
                s.push(b/a);
            }
            else{
                s.push(Integer.parseInt(val));
            }
        }

        return s.pop();
    }
}
