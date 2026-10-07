class Solution {
    public int singleNonDuplicate(int[] nums) {
       int n = nums.length;
       int s = 0 ;
       int e = n-1;

       while(s<=e){
        int mid = s+(e-s)/2;

        int currentValue = nums[mid];
        //to find prevValue
        int prevValue = -1;
        if(mid-1>=0){
            prevValue = nums[mid-1];
        } 
        //to find nextValue
        int nextValue = -1;
        if(mid+1<n){
            nextValue = nums[mid+1];
        }

        if(currentValue != prevValue && currentValue != nextValue){
            return currentValue;
        }

        // Pair is on RIGHT side
        if(currentValue != prevValue && currentValue == nextValue){
            int startIndex = mid;
            if(startIndex % 2 == 1){
                //startindex is oddd and pair is on right side and ans on left
                e = mid-1;
            }
            else{
                s = mid+1;
            }
        }

        // Pair is on LEFT side
        if(currentValue == prevValue && currentValue != nextValue){
            int EndingIndex = mid;
            if(EndingIndex % 2 == 1){
                //endingindex is oddd and pair on left so ans on right
                s = mid+1;
            }
            else {
                //endingindex is even so move left ans on left
                e = mid-1;
            }
        }

       } 
       return -1;
    }
}