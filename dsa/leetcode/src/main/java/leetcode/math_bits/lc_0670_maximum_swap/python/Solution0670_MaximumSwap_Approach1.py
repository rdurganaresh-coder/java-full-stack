# Problem: Maximum Swap
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-swap/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0670_MaximumSwap_Approach1:
    def maximumSwap(self, num: int) -> int:
        num_str = str(num)  # Convert num to string for easy manipulation
        n = len(num_str)
        max_num = num  # Track the maximum number found

        # Try all possible swaps
        for i in range(n):
            for j in range(i + 1, n):
                num_list = list(
                    num_str
                )  # Convert the string to list for swapping

                num_list[i], num_list[j] = (
                    num_list[j],
                    num_list[i],
                )  # Swap digits at index i and j
                temp = int(
                    "".join(num_list)
                )  # Convert the list back to string and then to integer

                max_num = max(
                    max_num, temp
                )  # Update max_num if the new number is larger

        return max_num  # Return the largest number after all possible swaps
