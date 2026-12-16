# Problem: Reorder List
# Approach: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
# Source: https://leetcode.com/problems/reorder-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0143_ReorderList_Approach2:
    def reorderList(self, head):

        if not head or not head.next:
            return

        # Step 1: Find Middle
        slow = head
        fast = head

        while fast.next and fast.next.next:
            slow = slow.next
            fast = fast.next.next

        # Step 2: Split List
        second = slow.next
        slow.next = None

        # Step 3: Reverse Second Half
        prev = None

        while second:
            nxt = second.next
            second.next = prev
            prev = second
            second = nxt

        second = prev

        # Step 4: Merge
        first = head

        while second:
            temp1 = first.next
            temp2 = second.next

            first.next = second
            second.next = temp1

            first = temp1
            second = temp2
