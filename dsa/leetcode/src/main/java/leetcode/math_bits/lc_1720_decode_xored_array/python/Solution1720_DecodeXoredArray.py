# Problem: Decode XORed Array
# Approach: 😼 O(n) Undo XOR with XOR; Important Concept: Beginner Friendly;
# Source: https://leetcode.com/problems/decode-xored-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1720_DecodeXoredArray:
    def decode(self, encoded, first):
        # Intuition: arr[i] = encoded[i - 1] ^ arr[i - 1], XOR undoes XOR
        n = len(encoded)
        arr = [0] * (n + 1)
        arr[0] = first
        for i in range(1, n + 1):
            arr[i] = encoded[i - 1] ^ arr[i - 1]
        return arr
