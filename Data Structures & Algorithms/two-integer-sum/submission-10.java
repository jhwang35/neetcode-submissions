class Solution {
    public int[] twoSum(int[] nums, int target) {
        // two pointer
        // hashmap store indices and loop once 

        HashMap<Integer, Integer> myMap = new HashMap<>();
        int[] res = new int[2];

        for (int i = 0; i < nums.length; i++){
            myMap.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++){
            int diff = target - nums[i];

            if (myMap.containsKey(diff) && myMap.get(diff) != i){
                res[0] = i;
                res[1] = myMap.get(diff);
                return res;
            }
        }
        return res;
            
        }
    }