# Problem: Longest Substring Of All Vowels in Order
# Approach: Regex oneliner, beats 99.19%
# Source: https://leetcode.com/problems/longest-substring-of-all-vowels-in-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1:
    def longestBeautifulSubstring(self, word: str) -> int:
        return max(map(len, re.findall('(?<!a)a+e+i+o+u+', word)), default=0)
