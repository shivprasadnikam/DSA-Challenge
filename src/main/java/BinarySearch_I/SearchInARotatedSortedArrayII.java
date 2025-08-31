package BinarySerach_I;

import java.util.ArrayList;

public class SearchInARotatedSortedArrayII {
    public boolean searchInARotatedSortedArrayII(ArrayList<Integer> nums, int k) {
        if(nums.isEmpty()){
            return false;
        }
        int low=0,high=nums.size()-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums.get(mid)==k) return true;
            if(nums.get(low)==nums.get(mid) && nums.get(mid)==nums.get(high)){
                // Handle duplicates: shrink both ends
                low=low+1;
                high=high-1;
                continue;
            }

            // check which half is sorted
            if(nums.get(low)<=nums.get(mid)){
                // left half is sorted
                if(nums.get(low)<=k && k<=nums.get(mid)){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else{
                // right half is sorted
                if(nums.get(mid)<=k && k<=nums.get(high)){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }

        }
        return false;

    }
}
