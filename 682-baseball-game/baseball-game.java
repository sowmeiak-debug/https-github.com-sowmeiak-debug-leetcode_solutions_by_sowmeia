class Solution {
    public int calPoints(String[] ops) {
          Stack<Integer> st = new Stack<>();
        for(String op : ops){
            if(op.equals("C") && !st.isEmpty()) st.pop();
            else if(op.equals("D") && !st.isEmpty()) st.push(st.peek()*2);
            else if(op.equals("+") && !st.isEmpty()) {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
            }
            else st.push(Integer.parseInt(op));
        }
        int sum = 0;
        for(int x : st) sum += x;
        return sum;
    }
}