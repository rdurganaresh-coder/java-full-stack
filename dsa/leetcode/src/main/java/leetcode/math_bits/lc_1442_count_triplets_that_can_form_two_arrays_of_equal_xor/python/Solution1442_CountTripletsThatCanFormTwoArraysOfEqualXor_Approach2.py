# Problem: Count Triplets That Can Form Two Arrays of Equal XOR
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2:
    def countTriplets(self, arr: List[int]) -> int:
        prefix_XOR = [0] + arr[:]
        size = len(prefix_XOR)

        # Perform XOR on consecutive elements in the modified array
        for i in range(1, size):
            prefix_XOR[i] ^= prefix_XOR[i - 1]

        count = 0

        # Iterate through the modified array to count triplets
        for start in range(size):
            for end in range(start + 1, size):
                if prefix_XOR[start] == prefix_XOR[end]:
                    # Increment the result by the count of valid triplets
                    count += end - start - 1

        return count
