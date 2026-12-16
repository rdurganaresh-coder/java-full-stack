# Problem: Count Good Triplets
# Approach: 🔥🌀 NARUTO VIDEO ROCK LEE 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠
# Source: https://leetcode.com/problems/count-good-triplets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1534_CountGoodTriplets_Approach3:
    def countGoodTriplets(self, arr: List[int], a: int, b: int, c: int) -> int:
        good_triplets = 0
        length = len(arr)

        for i in range(length):  # i is the first index
            for j in range(i + 1, length):  # j must be after i
                if abs(arr[i] - arr[j]) <= a:  # first condition check
                    for k in range(j + 1, length):  # k must be after j
                        # Check all three conditions
                        if abs(arr[j] - arr[k]) <= b and abs(arr[i] - arr[k]) <= c:
                            good_triplets += 1
                            # 🥋 Rock Lee: "Another success from persistence!" 🥳

        return good_triplets
