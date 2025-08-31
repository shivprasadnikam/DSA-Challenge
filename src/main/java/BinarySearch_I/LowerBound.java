package BinarySerach_I;

public class LowerBound {
    public int lowerBound(int[] nums, int x) {
        int firstIdx=nums.length;
        int start=0,end=nums.length-1;
        while(start<=end){
            // find mid
            int mid=start+(end-start)/2;
            // as mid is greater than x so firstIdx thats why are moving towards left side
            if(nums[mid]>=x){
                firstIdx=mid;
                end=mid-1;
            }else{
                // as mid is smaller than x so firstIdx thats why are moving towards right side

                start=mid+1;
            }
        }
        return firstIdx;
    }
}
