class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i =0 ;i< nums.length; i++ ){
            map.put(nums[i],i);
        }
        for (int[] operation : operations){

            int oldValue = operation[0];
            int newValue = operation[1];

            int index = map.get(oldValue);
            nums[index]= newValue;
            map.put(newValue,index);


        }
        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna