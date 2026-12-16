# Problem: Sort Vowels in a String
# Approach: Clean & Simple ✅ | Easy Explanation 💡 | Efficient ⚡ | Beginner-Friendly 👶 | Optimized ⚡
# Source: https://leetcode.com/problems/sort-vowels-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2785_SortVowelsInAString_Approach1(object):
    def sortVowels(self, s):
        vowels = []

        s_list = list(s)

        # collect all vowels
        for i in s_list:
            if i in "AEIOUaeiou":
                vowels.append(i)

        if vowels == []:
            return s

        # sort the vowels
        vowels.sort()

        count = 0

        # replace original vowels with sorted ones
        for j in range(len(s)):
            if s_list[j] in "AEIOUaeiou":
                s_list[j] = vowels[count]
                count += 1

        return "".join(s_list)
