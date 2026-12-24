class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1; 
        int right = Arrays.stream(piles).max().getAsInt();// max element in the pile 
        int result = 0;

        while(left<=right){
            int mid = (left + (right - left)/2);
            //compute the total hours 

            long totalTime = 0;
            for(int val : piles){
                totalTime += Math.ceil((double) val/mid);
            }

            if(totalTime <= h){
                result = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }

        }

        return result;
    }
}
