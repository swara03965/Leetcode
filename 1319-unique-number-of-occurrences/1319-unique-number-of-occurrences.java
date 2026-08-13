class Solution {

    static int getLowerBound (int arr[],int target){

        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
        
        while(s<=e){
            int mid = (s + e)/2;

            if(arr[mid] >= target){
                ans = mid;
                e = mid-1;
            }

            else{
                s = mid+1;
            }
        }
        return ans;
    }

    static int getUpperBound (int arr[],int target){

        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
        
        while(s<=e){
            int mid = (s + e)/2;

            if(arr[mid] <= target){
                s = mid+1;
            }

            else{
                ans = mid;
                e = mid-1;
            }
        }
        return ans;
    }

    public boolean uniqueOccurrences(int[] arr) {

        Arrays.sort(arr);

        HashSet<Integer> frequencies = new HashSet<>();

        int i = 0;

        while (i < arr.length) {

            int target = arr[i];

            int LBIndex = getLowerBound(arr, target);
            int UBIndex = getUpperBound(arr, target);

            int count = UBIndex - LBIndex;

            if (frequencies.contains(count)) {
                return false;
            }

            frequencies.add(count);

            i = UBIndex;
        }

        return true;

    }
}