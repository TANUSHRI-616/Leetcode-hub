class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s=new Stack<>();
        int i,sum=0;
        for(i=0; i<operations.length; i++){
            if(!operations[i].equals("C")&&!operations[i].equals("D")&&!operations[i].equals("+")){
                s.push(Integer.parseInt(operations[i]));
            }
            else if(operations[i].equals("+")){
                int a=s.pop();
                int b=s.peek();
                s.push(a);
                s.push(a+b);
            }
            else if(operations[i].equals("D")){
                s.push(2*s.peek());
            }
            else if(operations[i].equals("C")){
                s.pop();
            }
        }
        for(i=0; i<s.size(); i++){
            sum+=s.get(i);
        }
        return sum;
    }
}