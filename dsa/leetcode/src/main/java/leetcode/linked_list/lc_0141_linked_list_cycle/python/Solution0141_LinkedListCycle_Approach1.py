# Problem: Linked List Cycle
# Approach: 【Video】Using two pointers
# Source: https://leetcode.com/problems/linked-list-cycle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0141_LinkedListCycle_Approach1:
    def hasCycle(self, head: Optional[ListNode]) -> bool:

        fast = head
        slow = head

        while fast and fast.next:
            fast = fast.next.next
            slow = slow.next

            if fast == slow:
                return True

        return False
