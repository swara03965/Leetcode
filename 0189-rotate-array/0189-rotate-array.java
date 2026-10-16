class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        //Reverse the entire array
        Reverse(nums,0,n-1);
        //Reverse the k elements array
        Reverse(nums,0,k-1);
        //Reverse the remaining array
        Reverse(nums,k,n-1);

        }

        void Reverse(int[] nums, int s, int e){
            while(s <= e){
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;

                s++;
                e--;
            }
        }
    }
