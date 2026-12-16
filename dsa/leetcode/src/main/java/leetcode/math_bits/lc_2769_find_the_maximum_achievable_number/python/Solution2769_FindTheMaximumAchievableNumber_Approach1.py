# Problem: Find the Maximum Achievable Number
# Approach: Clean & Efficient ✨ | 100% Beats 💯 | Easy to Understand 🧠 | Beginner-Friendly 👶
# Source: https://leetcode.com/problems/find-the-maximum-achievable-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2769_FindTheMaximumAchievableNumber_Approach1:
    def theMaximumAchievableX(self, num, t):
        return num + 2 * t
