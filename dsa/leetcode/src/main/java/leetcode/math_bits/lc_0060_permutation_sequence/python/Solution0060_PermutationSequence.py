# Problem: Permutation Sequence
# Approach: Mathematical Approach |⚡CLEAN CODE⚡| ✅✅BEATS 94.83%🍨| 🗝️ EASY EXPLANATION🧊 |
# Source: https://leetcode.com/problems/permutation-sequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0060_PermutationSequence:
    def getPermutation(self, n: int, k: int) -> str:
        from math import factorial
        nums = list(range(1, n + 1))
        fact = factorial(n) // n
        k -= 1
        res = []
        while nums:
            res.append(str(nums[k // fact]))
            nums.pop(k // fact)
            if not nums:
                break
            k %= fact
            fact //= len(nums)
        return "".join(res)
