package BinarySerach_I;

public class UpperBound {
    public int upperBound(int[] nums, int x) {
        int lastOccurance=nums.length;
        int start=0,end=nums.length-1;
        while(start<=end){
            // find mid
            int mid=start+(end-start)/2;
            if(nums[mid]>x){
                end=mid-1;
                lastOccurance=mid;
            }else{
                start=mid+1;
            }
        }
        return lastOccurance;
    }
}
