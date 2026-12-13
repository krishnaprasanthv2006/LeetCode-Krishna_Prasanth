// Last updated: 13/12/2026, 19:31:14
1import java.util.*;
2
3class Solution {
4    public boolean uniqueOccurrences(int[] arr) {
5
6        HashMap<Integer, Integer> map = new HashMap<>();
7
8        for (int num : arr) {
9            map.put(num, map.getOrDefault(num, 0) + 1);
10        }
11
12        for (var i : map.entrySet()) {
13            for (var j : map.entrySet()) {
14
15                if (!i.getKey().equals(j.getKey()) &&
16                    i.getValue().equals(j.getValue())) {
17                    return false;
18                }
19            }
20        }
21
22        return true;
23    }
24}