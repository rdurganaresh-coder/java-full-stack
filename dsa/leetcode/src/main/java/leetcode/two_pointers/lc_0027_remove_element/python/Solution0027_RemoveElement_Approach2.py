# Problem: Remove Element
# Approach: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄
# Source: https://leetcode.com/problems/remove-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0027_RemoveElement_Approach2(object):
    def removeElement(self, nums, val):
        while val in nums:
            nums.remove(val)
