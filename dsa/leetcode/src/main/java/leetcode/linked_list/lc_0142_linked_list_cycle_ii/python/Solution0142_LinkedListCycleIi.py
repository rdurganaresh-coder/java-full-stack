# Problem: Linked List Cycle II
# Approach: 【Video】3 solutions - Two pointer, Set and Recursion
# Source: https://leetcode.com/problems/linked-list-cycle-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0142_LinkedListCycleIi:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow = fast = head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

            if slow == fast:
                break
        else: return None

        fast = head

        while fast != slow:
            fast = fast.next
            slow = slow.next

        return slow
