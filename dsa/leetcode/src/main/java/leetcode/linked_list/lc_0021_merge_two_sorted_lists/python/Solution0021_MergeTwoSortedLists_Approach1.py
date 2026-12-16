# Problem: Merge Two Sorted Lists
# Approach: 【Video】Using dummy pointer and recursion solution as a bonus
# Source: https://leetcode.com/problems/merge-two-sorted-lists/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0021_MergeTwoSortedLists_Approach1:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode()
        cur = dummy

        while list1 and list2:
            if list1.val > list2.val:
                cur.next = list2
                list2 = list2.next
            else:
                cur.next = list1
                list1 = list1.next

            cur = cur.next

        if list1:
            cur.next = list1
        else:
            cur.next = list2

        return dummy.next
