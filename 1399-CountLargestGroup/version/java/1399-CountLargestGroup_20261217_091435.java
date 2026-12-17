// Last updated: 12/17/2026, 9:14:35 AM
1class Solution {
2    public int countLargestGroup(int n) {
3        int []count=new int[37];
4        for(int i=1;i<=n;i++){
5            int dig=i;
6            int sum=0;
7            while(dig>0){
8            sum+=dig%10;
9            dig/=10;
10            }
11            count[sum]++;
12        }
13        int max=0;
14        for(int i=0;i<count.length;i++){
15            if(count[i]>max){
16                max=count[i];
17            }
18        }
19        int ans=0;
20        for(int i=0;i<count.length;i++){
21            if(count[i]==max){
22                ans++;
23            }
24        }
25        return ans;
26    }
27}