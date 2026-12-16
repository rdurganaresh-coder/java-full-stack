# Problem: Concatenation of Array
# Approach: Simple & Clean ✨ | One-Liner Py, JS, Dart🔥 | Beats 💯% | Easy Explanation 📘 | Beginner Friendly 🌱
# Source: https://leetcode.com/problems/concatenation-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1929_ConcatenationOfArray_Approach3:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        return nums + nums
