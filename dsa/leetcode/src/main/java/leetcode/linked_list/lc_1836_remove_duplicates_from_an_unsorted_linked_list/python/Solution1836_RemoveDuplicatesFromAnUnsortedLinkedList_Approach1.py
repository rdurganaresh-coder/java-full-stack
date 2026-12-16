# Problem: Remove Duplicates From an Unsorted Linked List
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1:
    def deleteDuplicatesUnsorted(self, head: ListNode) -> ListNode:
        dummy = ListNode(-1, head)
        frequency = {}
        temp = head
        current = dummy.next
        prev = dummy

        # Count occurrences of each value in the linked list.
        while temp:
            if temp.val in frequency:
                frequency[temp.val] += 1
            else:
                frequency[temp.val] = 1
            temp = temp.next

        # Traverse the list and remove nodes with values that appear more than
        # once.
        while current:
            if frequency[current.val] > 1:
                # Delete current node from the list
                prev.next = current.next
            else:
                prev = current
            current = current.next
        return dummy.next
