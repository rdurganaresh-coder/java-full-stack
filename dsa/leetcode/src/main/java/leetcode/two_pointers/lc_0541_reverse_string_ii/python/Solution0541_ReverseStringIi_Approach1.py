# Problem: Reverse String II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reverse-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0541_ReverseStringIi_Approach1(object):
    def reverseStr(self, s, k):
        a = list(s)
        for i in xrange(0, len(a), 2*k):
            a[i:i+k] = reversed(a[i:i+k])
        return "".join(a)
