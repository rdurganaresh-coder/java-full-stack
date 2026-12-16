# Problem: Convert Binary Number in a Linked List to Integer
# Approach: Linked List with MSBF->1-liner|beats 100%
# Source: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1:
    def getDecimalValue(self, head: Optional[ListNode]) -> int:
        ans, curr=0, head
        while curr:
            ans=(ans<<1)+curr.val
            curr=curr.next
        return ans
