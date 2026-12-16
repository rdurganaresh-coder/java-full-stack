# Problem: Check if Numbers Are Ascending in a Sentence
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/check-if-numbers-are-ascending-in-a-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1:
    def areNumbersAscending(self, s):
        s = s.split(" ")
        count = -1
        for i in s:
            if i.isdigit():
                if count == int(i):
                    return False
                elif count > int(i):
                    return False
                else:
                    count = int(i)
        return True
