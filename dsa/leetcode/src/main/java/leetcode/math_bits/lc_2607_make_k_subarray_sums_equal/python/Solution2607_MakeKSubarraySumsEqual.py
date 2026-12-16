# Problem: Make K-Subarray Sums Equal
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/make-k-subarray-sums-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2607_MakeKSubarraySumsEqual:
    def makeSubKSumEqual(self, a: List[int], k: int) -> int:
        k = gcd(len(a),k)
        return sum(sum(map(abs,map(sub,q:=a[i::k],repeat(median_low(q))))) for i in range(k))
