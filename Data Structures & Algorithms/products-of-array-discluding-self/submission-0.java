class Solution {

    public int[] productExceptSelf(int[] nums) {

        int[] arr1 = new int[nums.length];
        int[] arr2 = new int[nums.length];
        int[] arr3 = new int[nums.length];

        
        arr1[0] = nums[0];
        for(int i=1;i<nums.length;i++) {
            arr1[i] = arr1[i-1]*nums[i];
        }
        // arr -> 1 2 4 6
        // arr1 -> 1 2 8 48
        // arr2 -> 

        arr2[nums.length-1] = nums[nums.length-1];

        for(int j=nums.length-2;j>=0;j--)
        {
            arr2[j]=arr2[j+1]*nums[j];
        }

        int j=nums.length-1;
        
        arr3[0] = arr2[1];
        arr3[nums.length-1]=arr1[nums.length-2];

        for(int i=1;i<=nums.length-2;i++) {
            arr3[i]= arr1[i-1]*arr2[i+1];
        }
        
        return arr3;




        
        // int[] arr = new int[nums.length];
        
        // for(int i=0;i<nums.length;i++) {
        //     int result =1;

        //     for(int j=0;j<nums.length;j++) {
        //         if(i==j) {
        //             continue;
        //         }
        //         result = result*nums[j];
        //     }
        //     arr[i]=result;
            
        // }
        // return arr;
        

    }
}  
