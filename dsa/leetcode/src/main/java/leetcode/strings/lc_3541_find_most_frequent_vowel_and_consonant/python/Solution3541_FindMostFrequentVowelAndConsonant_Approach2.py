# Problem: Find Most Frequent Vowel and Consonant
# Approach: Simple & Clean ✨ | 100% Beats 🎵 | Easy Explanation 📘 | Beginner-Friendly 👶 | Efficient 
# Source: https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3541_FindMostFrequentVowelAndConsonant_Approach2:
    def maxFreqSum(self, s: str) -> int:
        con = 0
        vow = 0
        d_set = set(s)
        for i in d_set:
            if i in "aeiou":
                vow = max(vow, s.count(i))
            else:
                con = max(con, s.count(i))
        return con+vow
