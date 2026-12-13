// Last updated: 13/12/2026, 19:36:04
1import java.util.*;
2
3class Solution {
4    public char repeatedCharacter(String s) {
5
6        HashMap<Character, Integer> map = new HashMap<>();
7
8        for (char ch : s.toCharArray()) {
9
10            map.put(ch, map.getOrDefault(ch, 0) + 1);
11
12            if (map.get(ch) == 2) {
13                return ch;
14            }
15        }
16
17        return ' ';
18    }
19}