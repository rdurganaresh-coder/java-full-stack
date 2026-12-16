# Problem: Middle of the Linked List
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/middle-of-the-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0876_MiddleOfTheLinkedList_Approach2:
    def middleNode(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        slow = fast = head
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next

        return slow
