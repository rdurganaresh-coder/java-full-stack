# Problem: Count Triplets That Can Form Two Arrays of Equal XOR
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3:
    def countTriplets(self, arr: List[int]) -> int:
        prefix_XOR = [0] + arr
        size = len(prefix_XOR)
        count = 0

        # Performing XOR operation on the array elements
        for i in range(1, size):
            prefix_XOR[i] ^= prefix_XOR[i - 1]

        # Dictionaries to store counts and totals of XOR values encountered
        count_map = defaultdict(int)
        total_map = defaultdict(int)

        # Iterating through the array
        for i in range(size):
            # Calculating contribution of current element to the result
            count += (
                count_map[prefix_XOR[i]] * (i - 1) - total_map[prefix_XOR[i]]
            )

            # Updating total count of current XOR value
            total_map[prefix_XOR[i]] += i
            count_map[prefix_XOR[i]] += 1

        return count
