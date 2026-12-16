# Problem: Sum of Good Subsequences
# Approach: The most intuitive way to solve! (Beginner Friendly!)
# Source: https://leetcode.com/problems/sum-of-good-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3351_SumOfGoodSubsequences:
    def sumOfGoodSubsequences(self, nums: List[int]) -> int:
        mod = 10 ** 9 + 7
        ans = 0
        dic = defaultdict()
        for i in nums:
            if i in dic:
                dic[i][0] += i
                dic[i][1] += 1
            else:
                dic[i] = [i, 1]
            if i - 1 in dic:
                dic[i][0] += i * dic[i - 1][1] + dic[i - 1][0]
                dic[i][1] += dic[i - 1][1]
            if i + 1 in dic:
                dic[i][0] += i * dic[i + 1][1] + dic[i + 1][0]
                dic[i][1] += dic[i + 1][1]
        for i in dic:
            ans += dic[i][0] % mod
        return ans % mod
