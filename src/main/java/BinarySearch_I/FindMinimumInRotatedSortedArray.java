package BinarySerach_I;

import java.util.ArrayList;

public class FindMinimumInRotatedSortedArray {
    public int findMin(ArrayList<Integer> arr) {
        if(arr.isEmpty()) return -1;
        int low=0,high=arr.size()-1;
        while(low<high){
            int mid=low+(high-low)/2;

            if(arr.get(mid)<=arr.get(high)){
                // lies in left half
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return arr.get(low);
    }
}
