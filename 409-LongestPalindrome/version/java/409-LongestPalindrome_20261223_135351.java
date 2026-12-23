// Last updated: 23/12/2026, 13:53:51
1class Solution {
2    public int longestPalindrome(String s) {
3       HashMap <Character,Integer> map = new HashMap<>();
4       
5       for(char ch : s.toCharArray()){
6            map.put(ch,map.getOrDefault(ch,0)+1);
7       }
8       int count = 0; 
9       boolean found = false;
10       for(int freq : map.values()){
11        if(freq % 2  == 0)
12        count+=freq;
13
14        else {
15             count += freq - 1;
16             found = true;
17        }
18       
19       }
20       if(found)
21       count++;
22       
23       return count;
24    }
25}