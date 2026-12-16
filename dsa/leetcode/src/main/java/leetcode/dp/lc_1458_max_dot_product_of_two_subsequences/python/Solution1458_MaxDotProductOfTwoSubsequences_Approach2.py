# Problem: Max Dot Product of Two Subsequences
# Approach: ✅ Four Simple Lines of Code
# Source: https://leetcode.com/problems/max-dot-product-of-two-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1458_MaxDotProductOfTwoSubsequences_Approach2:
    def maxDotProduct(self, a: List[int], b: List[int]) -> int:
        for a,b in (a,b),(b,a):
            if all(v<0 for v in a) and all(v>0 for v in b): return max(a)*min(b)

        return (f:=cache(lambda i,j:i<len(a) and j<len(b) 
            and max(a[i]*b[j]+f(i+1,j+1),f(i+1,j),f(i,j+1))))(0,0)
