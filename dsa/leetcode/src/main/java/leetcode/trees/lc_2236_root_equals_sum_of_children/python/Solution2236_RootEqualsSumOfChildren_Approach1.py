# Problem: Root Equals Sum of Children
# Approach: Easiest One Liner Solution In All Languages!!! Must Check Out!!!
# Source: https://leetcode.com/problems/root-equals-sum-of-children/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2236_RootEqualsSumOfChildren_Approach1:
    def checkTree(self, root):
        return root.val == root.left.val + root.right.val
