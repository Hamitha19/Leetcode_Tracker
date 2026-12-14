// Last updated: 12/14/2026, 10:08:27 AM
1class Solution {
2    public boolean isStrictlyPalindromic(int n) {
3        for(int i=2;i<=n-2;i++){
4            String s=Integer.toString(n,i);
5            String rev=new StringBuilder(s).reverse().toString();
6            if(!s.equals(rev)){
7                return false;
8            }
9        }
10        return true;
11    }
12}