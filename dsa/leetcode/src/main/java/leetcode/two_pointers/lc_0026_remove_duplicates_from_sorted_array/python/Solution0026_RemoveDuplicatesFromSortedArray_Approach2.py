# Problem: Remove Duplicates from Sorted Array
# Approach: 🌟 "Best Solution Ever! 🚀 Python, Java, C++, C, JavaScript, Go, C#, Kotlin, TypeScript, Swift 💻🌟"
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0026_RemoveDuplicatesFromSortedArray_Approach2:
    def removeDuplicates(self, nums):
        index = 1
        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1]:
                nums[index] = nums[i]
                index += 1
        return index
