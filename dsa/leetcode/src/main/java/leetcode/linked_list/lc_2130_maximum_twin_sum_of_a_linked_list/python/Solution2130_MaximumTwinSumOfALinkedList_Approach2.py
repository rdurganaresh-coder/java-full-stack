# Problem: Maximum Twin Sum of a Linked List
# Approach: Simplest way to solve Maximum Twin Sum of a Linked List
# Source: https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution2130_MaximumTwinSumOfALinkedList_Approach2:
    def pairSum(self, head: Optional[ListNode]) -> int:
        ans = 0
        newList = None
        current = head
        currHalf = head

        while currHalf and currHalf.next:
            currHalf = currHalf.next.next
            temp = current.next
            current.next = newList
            newList = current
            current = temp

        while current:
            ans = max(ans, current.val + newList.val)
            current = current.next
            newList = newList.next

        return ans
