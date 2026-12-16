# Problem: Partition List
# Approach: [Beats 100%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/partition-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0086_PartitionList_Approach2:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:
        less_dummy = ListNode(0)
        greater_dummy = ListNode(0)

        less = less_dummy
        greater = greater_dummy

        while head:
            if head.val < x:
                less.next = head
                less = less.next
            else:
                greater.next = head
                greater = greater.next
            head = head.next

        greater.next = None
        less.next = greater_dummy.next

        return less_dummy.next
