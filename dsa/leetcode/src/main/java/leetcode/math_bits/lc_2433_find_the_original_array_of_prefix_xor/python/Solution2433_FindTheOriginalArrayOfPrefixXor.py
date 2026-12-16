# Problem: Find The Original Array of Prefix Xor
# Approach: 😼 O(n) Time O(1) Space using XOR; Important Concept: Beginner Friendly
# Source: https://leetcode.com/problems/find-the-original-array-of-prefix-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2433_FindTheOriginalArrayOfPrefixXor:
    def findArray(self, pref):
        # Intuition: arr[i] = pref[i] ^ (arr[0] ^ ... ^ arr[i - 1])
        n = len(pref)
        arr = [0] * n
        for i in range(n):
            # XOR of arr[0..i-1]
            x = 0
            for j in range(i):
                x ^= arr[j]
            arr[i] = pref[i] ^ x
        return arr
