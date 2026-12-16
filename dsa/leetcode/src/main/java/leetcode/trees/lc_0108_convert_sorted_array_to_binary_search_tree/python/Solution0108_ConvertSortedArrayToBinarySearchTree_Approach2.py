# Problem: Convert Sorted Array to Binary Search Tree
# Approach: [Beats 100% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2:
    def sortedArrayToBST(self, nums: List[int]) -> Optional[TreeNode]:
        def build(start, end):
            if start == end:
                return None
            mid = (start + end) // 2
            root = TreeNode(nums[mid])
            root.left = build(start, mid)
            root.right = build(mid + 1, end)
            return root
        return build(0, len(nums))
