// Last updated: 12/7/2026, 4:30:20 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        int i=0;
4        int j=0;
5        int k=nums.length-1;
6
7        while(i<k && j<=k){
8            if(j<i){
9                j=i;
10            }
11            if(nums[j]==0){
12                int temp = nums[i];
13                nums[i] = nums[j];
14                nums[j] = temp;
15                i++;
16            }else if(nums[j]==2){
17                int temp = nums[k];
18                nums[k] = nums[j];
19                nums[j] = temp;
20                k--;
21            }else{
22                while(nums[i]==0){
23                    i++;
24                }
25                while(nums[k]==2){
26                    k--;
27                }
28                j++;
29            }
30        }
31    }
32}