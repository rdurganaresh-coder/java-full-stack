# Problem: Remove Duplicates from Sorted Array II
# Approach: 🌟 "Best Solution Ever! 🚀 Python, Java, C++, C, JavaScript, Go, C#, Kotlin, TypeScript, Swift 💻🌟"
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach1:
    def removeDuplicates(self, nums: List[int]) -> int:
        count = 0
        current = 1
        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1]:
                count = 0
                nums[current] = nums[i]
                current += 1
            else:
                count += 1
                if count <= 1:
                    nums[current] = nums[i]
                    current += 1
        return current
