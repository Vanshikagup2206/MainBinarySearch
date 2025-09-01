package MainBinarySearch;

public class KokoEatingBanana {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = max(piles);

        while(start < end){
            int mid = (start + end) / 2; //k
            int totalHours = 0;

            for(int i = 0; i < piles.length; i++){
                totalHours += (piles[i] + mid - 1) / mid;  //totalHours += Math.ceil(piles[i] / mid);
                if (totalHours > h) break;
            }

            if(totalHours <= h){
                end = mid;
            }else{
                start = mid + 1;
            }
        }
        return start;
    }

    int max(int[] piles){
        int max = piles[0];
        for(int i = 1; i < piles.length; i++){
            if(piles[i] > max){
                max = piles[i];
            }
        }
        return max;
    }
}