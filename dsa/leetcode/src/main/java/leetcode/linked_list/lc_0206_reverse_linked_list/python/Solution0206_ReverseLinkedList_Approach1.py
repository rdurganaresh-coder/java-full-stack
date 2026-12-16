# Problem: Reverse Linked List
# Approach: 【Video】Solution with visualization
# Source: https://leetcode.com/problems/reverse-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0206_ReverseLinkedList_Approach1:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        node = None

        while head:
            temp = head.next
            head.next = node
            node = head
            head = temp

        return node
