// Last updated: 12/14/2026, 9:54:27 AM
1class Solution {
2    public boolean findSubarrays(int[] nums) {
3        HashSet <Integer> set=new HashSet<>();
4        for(int i=0;i<nums.length-1;i++){
5            int sum=nums[i]+nums[i+1];
6            if(set.contains(sum)){
7                return true;
8            }else{
9                set.add(sum);
10            }
11        }
12        return false;
13    }
14}