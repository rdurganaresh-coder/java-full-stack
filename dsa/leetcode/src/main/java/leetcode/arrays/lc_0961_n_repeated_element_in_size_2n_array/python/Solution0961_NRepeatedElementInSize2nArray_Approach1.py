# Problem: N-Repeated Element in Size 2N Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/n-repeated-element-in-size-2n-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0961_NRepeatedElementInSize2nArray_Approach1(object):
    def repeatedNTimes(self, A):
        count = collections.Counter(A)
        for k in count:
            if count[k] > 1:
                return k
