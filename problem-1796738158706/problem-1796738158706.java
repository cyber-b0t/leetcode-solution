// Last updated: 12/8/2026, 7:25:58 PM
1class Solution {
2    public String count(String n){
3        String ans="";
4        char p = n.charAt(0);
5        int count=1;
6        for(int i=1;i<n.length();i++){
7            char c = n.charAt(i);
8
9            if(c==p){
10                count++;
11            }else{
12                ans+=count;
13                ans+=p;
14                p=c;
15                count=1;
16            }
17        }
18
19        ans+=count;
20        ans+=p;
21
22        return ans;
23    }
24    public String countAndSay(int n) {
25        String ans="1";
26        for(int i=1;i<n;i++){
27            ans = count(ans);
28        }
29        return ans;
30    }
31}