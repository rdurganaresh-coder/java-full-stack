# Problem: Two Sum
# Approach: ✅ Hash Table | Python | C++ | Java | JS | C# | Go | Rust | Swift | Kotlin | PHP | Dart
# Source: https://leetcode.com/problems/two-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0001_TwoSum_Approach3:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        num_map = {}  # Hash table to store number and its index
        for i, num in enumerate(nums):
            complement = target - num  # Find the complement
            if complement in num_map:
                return [num_map[complement], i]  # Return indices of complement and current number
            num_map[num] = i  # Store the number with its index
