# Problem: Sum Root to Leaf Numbers
# Approach: Easy Python3 || Java || easy solution ||100 ms
# Source: https://leetcode.com/problems/sum-root-to-leaf-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
#class TreeNode:
#    def __init__(self, x):
#        self.val = x
#        self.left = None
#        self.right = None

class Solution0129_SumRootToLeafNumbers_Approach2:
    def getresult(self, root, result, tempresult):
        if root is None:
            return
        tempresult = tempresult * 10 + root.val
        if root.left is None and root.right is None:
            result[0] += tempresult
            return
        self.getresult(root.left, result, tempresult)
        self.getresult(root.right, result, tempresult)

    def sumNumbers(self, root):
        result = [0]  # Using a list to hold the result as a mutable object
        tempresult = 0
        self.getresult(root, result, tempresult)
        return result[0]
