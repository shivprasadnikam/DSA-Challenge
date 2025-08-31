package BinarySerach_I;

import java.util.Arrays;

public class FindTheSmallestDivisor {
    public int findSum(int [] arr,int divisor){
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum += (arr[i] + divisor - 1) / divisor;  // ceil division
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int limit) {
        int start=1 , end= Arrays.stream(nums).max().getAsInt(); // max element
        int minDivisor=end;
        while(start<=end){
            int mid=start+(end-start)/2;
            int val=findSum(nums,mid);
            if(val<=limit){
                minDivisor=mid;
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return minDivisor;
    }

}
