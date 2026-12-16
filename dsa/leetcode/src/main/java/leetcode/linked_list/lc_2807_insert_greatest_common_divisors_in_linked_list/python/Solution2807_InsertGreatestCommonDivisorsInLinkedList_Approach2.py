# Problem: Insert Greatest Common Divisors in Linked List
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

import math

class Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2:
    def insertGreatestCommonDivisors(self, head):   
        def iterl(head):
            curr = head
            while curr is not None and curr.next is not None:
                new_gcd = math.gcd(curr.val, curr.next.val)
                insert_after(curr, new_gcd)
                curr = curr.next.next

        def insert_after(prev, new_val):
            if prev is None:
                return

            new_node = ListNode(new_val)
            new_node.next = prev.next
            prev.next = new_node

        iterl(head)
        return head
