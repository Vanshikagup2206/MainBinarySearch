package MainBinarySearch;

public class FindPeakElement {
    public int findPeakElement(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        if(nums.length <= 1){
            return end;
        }

        while(start < end){
            int mid = (start + end) / 2;

            if(nums[mid] < nums[mid + 1]){
                start = mid + 1;
            }else if(nums[mid] > nums[mid + 1]){
                end = mid;
            }
        }

        return start;
    }
}