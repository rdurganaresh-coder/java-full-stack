# Problem: Maximum Depth of N-ary Tree
# Approach: 💢☠💫Easiest👾Faster✅💯 Lesser🧠 🎯 C++✅Python3🐍✅Java✅C✅Python🐍✅C#✅
# Source: https://leetcode.com/problems/maximum-depth-of-n-ary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


#Python3 Code
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""

class Solution0559_MaximumDepthOfNAryTree:
    def maxDepth(self, root: 'Node') -> int:
        if not root:
            return 0
        if len(root.children) == 0:
            return 1
        n = -1
        for node in root.children:
            n = max(n, self.maxDepth(node) + 1)
        return n
