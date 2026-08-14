class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        
        int n = arr.length;
        int s = 0; 
        int e = n-1;
        int ans = -1;
        
        while(s <= e){
            int mid = s + (e-s)/2;

            if(arr[mid] < arr[mid + 1]){
               //Im in ascending part and need to move to greater one or right side so 
               s = mid + 1;
            }
            else {
                //arr[mid] >= arr[mid + ]
                //I'm in descending part need to move to left by first storing the ans and then so

                ans = mid;
                e = mid - 1; 
            }
        }  
        return ans;
    }
}