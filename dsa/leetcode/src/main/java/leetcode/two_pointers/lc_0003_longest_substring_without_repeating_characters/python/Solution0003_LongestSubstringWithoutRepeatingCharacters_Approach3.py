# Problem: Longest Substring Without Repeating Characters
# Approach: [Beats 100%🔥] | Sliding Window Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/longest-substring-without-repeating-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3:
    def lengthOfLongestSubstring(self, s: str) -> int:
        arr = [False] * 128
        l = r = 0
        max_len = 0

        while r < len(s):
            if not arr[ord(s[r])]:
                arr[ord(s[r])] = True
                max_len = max(max_len, r - l + 1)
                r += 1
            else:
                arr[ord(s[l])] = False
                l += 1
        return max_len
