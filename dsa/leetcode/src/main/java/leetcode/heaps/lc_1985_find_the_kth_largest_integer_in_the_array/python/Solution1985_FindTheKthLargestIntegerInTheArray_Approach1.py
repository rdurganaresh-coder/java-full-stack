# Problem: Find the Kth Largest Integer in the Array
# Approach: 💻🔢 Crack the Code: K-th Largest Number from Stringified Integers || Beats 100% || 0 ms ||
# Source: https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution1985_FindTheKthLargestIntegerInTheArray_Approach1:
    def kthLargestNumber(self, nums: List[str], k: int) -> str:
        # Step 1: Convert strings to integers
        num_list = [int(num) for num in nums]

        # Step 2: Sort the list in ascending order
        num_list.sort()

        # Step 3: Get the k-th largest element
        kth_largest = num_list[len(num_list) - k]

        # Step 4: Convert the result back to string
        return str(kth_largest)
