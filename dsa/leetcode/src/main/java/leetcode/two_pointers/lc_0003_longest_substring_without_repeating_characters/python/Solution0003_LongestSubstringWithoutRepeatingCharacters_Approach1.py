# Problem: Longest Substring Without Repeating Characters
# Approach: 【Video】3 ways to solve this question - sliding window, set, hashing and the last position
# Source: https://leetcode.com/problems/longest-substring-without-repeating-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1:
    def lengthOfLongestSubstring(self, s: str) -> int:
        left = max_length = 0
        char_set = set()

        for right in range(len(s)):
            while s[right] in char_set:
                char_set.remove(s[left])
                left += 1

            char_set.add(s[right])
            max_length = max(max_length, right - left + 1)

        return max_length
