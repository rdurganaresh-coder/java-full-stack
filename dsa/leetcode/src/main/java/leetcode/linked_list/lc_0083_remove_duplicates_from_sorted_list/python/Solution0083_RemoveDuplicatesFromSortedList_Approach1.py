# Problem: Remove Duplicates from Sorted List
# Approach: 【Video】Explain important points
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0083_RemoveDuplicatesFromSortedList_Approach1:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        res = head

        while head and head.next:
            if head.val == head.next.val:
                head.next = head.next.next
            else:
                head = head.next

        return res
