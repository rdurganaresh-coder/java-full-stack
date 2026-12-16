# Problem: Remove Duplicates from Sorted List II
# Approach: 🧹 LeetCode 82: Remove Duplicates from Sorted List II (Brute → Optimal) | Cpp | Java | Python
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0082_RemoveDuplicatesFromSortedListIi_Approach3:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        freq = {}
        curr = head
        while curr:
            freq[curr.val] = freq.get(curr.val, 0) + 1
            curr = curr.next

        dummy = ListNode(0)
        tail = dummy
        curr = head
        while curr:
            if freq[curr.val] == 1:
                tail.next = ListNode(curr.val)
                tail = tail.next
            curr = curr.next
        return dummy.next
