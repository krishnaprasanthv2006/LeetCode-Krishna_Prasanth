// Last updated: 13/12/2026, 19:37:24
1import java.util.*;
2
3class Solution {
4    public int sumOfUnique(int[] nums) {
5
6        HashMap<Integer, Integer> map = new HashMap<>();
7
8        for (int num : nums) {
9            map.put(num, map.getOrDefault(num, 0) + 1);
10        }
11
12        int sum = 0;
13
14        for (int key : map.keySet()) {
15            if (map.get(key) == 1) {
16                sum += key;
17            }
18        }
19
20        return sum;
21    }
22}