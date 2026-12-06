class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i<n; i++){
            int val = Math.abs(nums[i]);
            int idx = val-1;

            if(nums[idx]<0){
                result.add(val);
            }else{
                nums[idx] *= -1;
            }
        }
        return result;
    }
}