# Problem: Replace Non-Coprime Numbers in Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/replace-non-coprime-numbers-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        ans = list()
        for num in nums:
            while ans:
                g = math.gcd(ans[-1], num)
                if g > 1:
                    num = ans[-1] // g * num
                    ans.pop()
                else:
                    break
            ans.append(num)

        return ans
