# Problem: Middle of the Linked List
# Approach: simple solution for beginners
# Source: https://leetcode.com/problems/middle-of-the-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0876_MiddleOfTheLinkedList_Approach1:
    def middleNode(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow = head
        fast = head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        return slow
