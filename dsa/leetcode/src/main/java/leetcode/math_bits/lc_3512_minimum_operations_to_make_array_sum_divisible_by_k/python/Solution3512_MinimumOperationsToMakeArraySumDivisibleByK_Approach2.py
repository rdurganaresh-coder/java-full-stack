# Problem: Minimum Operations to Make Array Sum Divisible by K
# Approach: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift ||
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2(object):
    def minOperations(self, nums, k):
        return sum(nums) % k
