# Problem: Maximum Twin Sum of a Linked List
# Approach: Floyd's Tortoise & Hare | Reverse In-place || Stack || DFS 
# Source: https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2130_MaximumTwinSumOfALinkedList_Approach1:
    def pairSum(self, head: Optional[ListNode]) -> int:
        half = []
        slow = fast = head

        while fast and fast.next:
            half.append(slow.val)
            slow = slow.next
            fast = fast.next.next

        res = 0
        while slow:
            res = max(res, half.pop() + slow.val)
            slow = slow.next

        return res
