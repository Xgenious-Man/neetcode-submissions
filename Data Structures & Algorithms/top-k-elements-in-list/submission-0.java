class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         HashMap<Integer,Integer> hm = new HashMap<>();

         for(int i=0;i<nums.length;i++) {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
         }

        List<Integer>[] bucket = new List[nums.length+1];

        for(int num : hm.keySet()) {
            int freq = hm.get(num);

            if(bucket[freq] == null) {
                bucket[freq] = new ArrayList<Integer>();
            }

            bucket[freq].add(num);
        }

        List<Integer> result = new ArrayList<>();
        for(int i = nums.length;i>=0;i--) {
            if(bucket[i]!=null) {

                for(int ele: bucket[i]) {
                    result.add(ele);

                    if(result.size() == k) {
                        break;
                    }
                }

            }

             if(result.size() == k) {
                break;
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();


    }
}
