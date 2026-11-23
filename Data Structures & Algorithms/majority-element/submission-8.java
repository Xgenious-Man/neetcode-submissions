class Solution {
    public int majorityElement(int[] nums) {

        int len = nums.length; // 9

        if(len ==1)
        return nums[0];

        int result = nums[0]; // 1
        int count = 1;

    for(int i=1;i<len;i++) {

        if(count == 0)
        {
            result = nums[i];
            count++;
            continue;
        }

        if(nums[i] == result)
        {
            count++;
        }
        else{
            count--;  
        }
    }

    return result;



//         HashMap<Integer,Integer> hm = new HashMap<>();

//         int len = nums.length;

//         if(len ==1)
//         {
//             return nums[0];
//         }
//         for(int i=0;i<nums.length;i++) {

//             if(hm.containsKey(nums[i]))
//             {
//                 int temp = hm.get(nums[i]);
                
//                 hm.put(nums[i],temp+1);

//                 if(temp+1>len/2)
//                 return nums[i];
                
//             }
//             else{
//                 hm.put(nums[i],1);
//             }   
//         }

//         return -1;
    }
}

        


    //    int result =-1;
    //    HashMap<Integer,Integer> hm = new HashMap<>();
    //    int len =  nums.length;
    //    for(int i=0; i<len;i++) {
    //       hm.put(nums[i],hm.getOrDefault(nums[i], 0)+1);
    //        if(hm.get(nums[i])>len/2)
    //        {
    //             result = nums[i];
    //             break;
    //        } 
    //    }
    //    return result;

    // int result;
    // int count = 0;
    // int candidate = 0;

// this is called Boyer-Moore Voting Algorithm.

// Imagine every occurrence of the majority element cancels out one occurrence of a different element.

// Since the majority appears more than n/2 times, it can never be completely canceled.

    //  for(int i=0; i<nums.length;i++) {
    //     if(count == 0) {
    //         candidate = nums[i];
            
    //     }
    //     if(nums[i] == candidate) {
    //         count++;
    //     }
    //     else {
    //         count--;
    //      }
        
    //     }
    //     return candidate;
    //  }
    // }
