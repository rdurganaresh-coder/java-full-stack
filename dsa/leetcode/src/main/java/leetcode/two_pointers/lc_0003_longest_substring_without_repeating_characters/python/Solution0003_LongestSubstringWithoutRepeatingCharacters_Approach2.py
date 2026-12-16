# Problem: Longest Substring Without Repeating Characters
# Approach: ✅ 3 Methods | Beats 100% 🔥 | Beginner Friendly Explanation 🧠 | Easy to Understand
# Source: https://leetcode.com/problems/longest-substring-without-repeating-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2(object):
    def lengthOfLongestSubstring(self, s):
        """
        :type s: str
        :rtype: int
        """
        n = len(s)
        res = 0
        for i in range(n):
            seen = set()
            for j in range(i, n):
                if s[j] in seen:
                    break
                else:
                    seen.add(s[j])
                    res = max(res, j - i + 1)
        return res
