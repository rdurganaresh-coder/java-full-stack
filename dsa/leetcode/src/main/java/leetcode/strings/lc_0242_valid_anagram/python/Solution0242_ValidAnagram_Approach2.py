# Problem: Valid Anagram
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | 3-Liner 📝| Easy to Understand 💡 
# Source: https://leetcode.com/problems/valid-anagram/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0242_ValidAnagram_Approach2:
    def isAnagram(self, s, t):
        if len(s) != len(t):
            return False

        arr = [0] * 26

        for i in range(len(s)):
            arr[ord(s[i]) - ord('a')] += 1
            arr[ord(t[i]) - ord('a')] -= 1

        for check in arr:
            if check != 0:
                return False
        return True
