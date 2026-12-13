// Last updated: 13/12/2026, 12:00:29
1import java.util.*;
2
3class Solution {
4    public int majorityElement(int[] nums) {
5        HashMap<Integer, Integer> map = new HashMap<>();
6
7        int n = nums.length;
8
9        for (int num : nums) {
10            map.put(num, map.getOrDefault(num, 0) + 1);
11
12            if (map.get(num) > n / 2) {
13                return num;
14            }
15        }
16
17        return -1;
18    }
19}