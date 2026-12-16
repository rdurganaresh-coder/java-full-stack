# Problem: Longest Substring Of All Vowels in Order
# Approach: Python 🔥 || Sliding Window & Smart Jump 🧠 || Stretch and Skip 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1839_LongestSubstringOfAllVowelsInOrder_Approach2:
    def longestBeautifulSubstring(self, word: str) -> int:
        n = len(word)
        i = 0
        length = 0

        while i < n:
            if word[i] != "a":
                i += 1
                continue

            j = i
            unique = 1
            while j + 1 < n and word[j + 1] >= word[j]:
                if word[j + 1] != word[j]:
                    unique += 1
                j += 1

            if unique == 5:
                length = max(length, j - i + 1)

            i = j + 1

        return length
