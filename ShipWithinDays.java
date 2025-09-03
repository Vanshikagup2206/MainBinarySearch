package MainBinarySearch;

public class ShipWithinDays {
    public int shipWithinDays(int[] weights, int days) {
        int start = max(weights); //the minimum possible ship capacity
        int end = sum(weights); //the maximum possible ship capacity

        while(start < end){
            int mid = (start + end) / 2; //ship capacity
            int daysUsed = 1;
            int load = 0;

            for(int i = 0; i < weights.length; i++){
                load += weights[i];

                if(load > mid){
                    daysUsed++;
                    load = weights[i];
                }

                if (daysUsed > days) break;
            }

            if(daysUsed <= days){
               end = mid;
            }else{
                start = mid + 1;
            }
        }
        return start;
    }

    int max(int[] weights){
        int max = weights[0];
        for(int i = 1; i < weights.length; i++){
            if(weights[i] > max){
                max = weights[i];
            }
        }
        return max;
    }

    int sum(int[] weights){
        int sum = 0;
        for(int i = 0; i < weights.length; i++){
            sum += weights[i];
        }
        return sum;
    }
}