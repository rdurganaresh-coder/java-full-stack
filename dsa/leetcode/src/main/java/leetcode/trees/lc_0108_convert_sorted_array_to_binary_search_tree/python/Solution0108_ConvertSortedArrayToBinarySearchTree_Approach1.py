# Problem: Convert Sorted Array to Binary Search Tree
# Approach: 【Video】Find middle of Tree or Subtree!
# Source: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1:
    def sortedArrayToBST(self, nums: List[int]) -> Optional[TreeNode]:

        def convert(left, right):            
            if left > right:
                return

            mid = (left + right) // 2

            node = TreeNode(nums[mid])

            node.left = convert(left, mid - 1)
            node.right = convert(mid + 1, right)

            return node

        return convert(0, len(nums) - 1)
