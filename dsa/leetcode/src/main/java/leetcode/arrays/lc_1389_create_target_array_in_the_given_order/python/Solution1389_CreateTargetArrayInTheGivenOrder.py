# Problem: Create Target Array in the Given Order
# Approach: ✅ Clean & Simple | 🚀 Beats 100% | 🧼 4-Line Python | 👶 Beginner-Friendly | 💡 Easy Explanation
# Source: https://leetcode.com/problems/create-target-array-in-the-given-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1389_CreateTargetArrayInTheGivenOrder(object):
    def createTargetArray(self, nums, index):
        target = []
        for i in range(len(nums)):
            target.insert(index[i], nums[i])
        return target
