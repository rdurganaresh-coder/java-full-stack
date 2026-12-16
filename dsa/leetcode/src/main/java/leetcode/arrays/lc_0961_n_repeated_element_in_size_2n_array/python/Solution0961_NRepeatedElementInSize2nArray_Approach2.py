# Problem: N-Repeated Element in Size 2N Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/n-repeated-element-in-size-2n-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0961_NRepeatedElementInSize2nArray_Approach2(object):
    def repeatedNTimes(self, A):
        for k in xrange(1, 4):
            for i in xrange(len(A) - k):
                if A[i] == A[i+k]:
                    return A[i]
