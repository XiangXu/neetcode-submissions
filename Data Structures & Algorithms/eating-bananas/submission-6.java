class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = Arrays.stream(piles).max().getAsInt();
        int eatRate = high;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            long timeToEat = 0;
            for(int pile : piles) {
                timeToEat += Math.ceil((double) pile / mid);
            }
            if(timeToEat <= h) {
                eatRate = mid;
                high = mid- 1;
            }
            else {
                low = mid + 1;
            }
        }

        return eatRate;
    }
}
