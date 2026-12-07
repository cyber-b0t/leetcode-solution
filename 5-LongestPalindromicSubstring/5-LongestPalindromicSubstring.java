// Last updated: 12/7/2026, 5:56:01 PM
1class Solution {
2    public String longestPalindrome(String s) {
3        int start = 0;
4        int end = 0;
5        
6        for(int i=0;i<2*s.length()-1;i++){
7            int left=0;
8            int right=0;
9
10            if(i%2==0){
11
12                int idx = i/2;
13                left = idx-1;
14                right = idx+1;
15                
16            }else{
17                left = i/2;
18                right = left+1;
19            }
20
21            while(left>=0 && right<=s.length()-1){
22                if(s.charAt(left)==s.charAt(right)){
23                    if(right-left > end-start) {
24                        start = left;
25                        end = right;
26                    }
27                }else{
28                    break;
29                }
30
31                left--;
32                right++;
33            }
34        }
35
36        return s.substring(start,end+1);
37    }
38}