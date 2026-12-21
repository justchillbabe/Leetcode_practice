class Solution {
public:
    int majorityElement(vector<int>& nums) {
        //Boyer Moore algorithm
        int maj = NULL;
        int count = 0;
        for(int i = 0; i<nums.size(); i++){
            if(nums[i]==maj){
                count ++;
            }else if(count == 0){
                maj = nums[i];
                count = 1;
            }else{
                count --;
            }
        }
        return maj;
    }
};