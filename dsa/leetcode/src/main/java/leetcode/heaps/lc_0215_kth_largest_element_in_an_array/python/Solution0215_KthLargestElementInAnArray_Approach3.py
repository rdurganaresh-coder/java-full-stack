# Problem: Kth Largest Element in an Array
# Approach: ✅ Five Simple Lines of Code
# Source: https://leetcode.com/problems/kth-largest-element-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0215_KthLargestElementInAnArray_Approach3:
    def findKthLargest(self, a, k):
        p,l,m,r = choice(a),[],[],[]
        for v in a: (m,l,r)[(p<v)-(v<p)].append(v)
        if k<=len(l): return self.findKthLargest(l,k)
        if len(l)+len(m)<k: return self.findKthLargest(r,k-len(l)-len(m))
        return p
