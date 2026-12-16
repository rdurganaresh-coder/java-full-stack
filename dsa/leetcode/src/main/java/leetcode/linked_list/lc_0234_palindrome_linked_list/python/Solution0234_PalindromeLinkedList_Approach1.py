# Problem: Palindrome Linked List
# Approach: 💡 Interview Approach - 4 Approach : List, Stack, Recursion, Two Pointer Approach
# Source: https://leetcode.com/problems/palindrome-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0234_PalindromeLinkedList_Approach1:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        list_vals = []
        while head:
            list_vals.append(head.val)
            head = head.next

        left, right = 0, len(list_vals) - 1
        while left < right and list_vals[left] == list_vals[right]:
            left += 1
            right -= 1
        return left >= right
