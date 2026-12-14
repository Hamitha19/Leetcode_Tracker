// Last updated: 12/14/2026, 10:17:56 AM
1class Solution {
2    public int mostFrequentEven(int[] nums) {
3        Arrays.sort(nums);
4        int max=0;
5        int index=-1;
6        for(int i=0;i<nums.length;i++){
7            int count=1;
8            if(nums[i]%2==0){
9            for(int j=i+1;j<nums.length;j++){
10            if(nums[i]==nums[j]){
11                count++;
12
13            }
14            }
15            if(count>max){
16                max=count;
17                index=nums[i];
18            }
19            }
20        }
21        return index;
22    }
23}