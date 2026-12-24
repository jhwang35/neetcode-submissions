class Solution {
    public boolean hasDuplicate(int[] nums) {
        // hash set, check if item is in set

        if (nums.length <= 1){
            return false;
        }

        HashSet<Integer> mySet = new HashSet<>();

        for (int num : nums){
            if (mySet.contains(num)){
                return true;
            }
            else{
                mySet.add(num);
            }
        }
        return false;
        

    }
}