class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<int[]> stack = new Stack<>();   // pair:[temp, index]

        for(int i=0; i<temperatures.length; i++){
            int val = temperatures[i];

            while(!stack.isEmpty() && val > stack.peek()[0]){
                int[] pair = stack.pop();
                result[pair[1]] = i - pair[1];
            }

            stack.push(new int[]{val , i});
        }

        return result;
    }
}
