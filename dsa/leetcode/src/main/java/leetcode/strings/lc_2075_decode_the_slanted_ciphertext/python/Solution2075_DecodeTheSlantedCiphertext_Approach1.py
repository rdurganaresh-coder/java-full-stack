# Problem: Decode the Slanted Ciphertext
# Approach: ⚡️Solution of the Day || 0ms runtime ||🎯99.78% Beats || ✅ Step by Step Explanation
# Source: https://leetcode.com/problems/decode-the-slanted-ciphertext/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2075_DecodeTheSlantedCiphertext_Approach1:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        if rows == 1:
            return encodedText

        n = len(encodedText)
        cols = n // rows
        res = []

        for c in range(cols):
            r, j = 0, c
            while r < rows and j < cols:
                res.append(encodedText[r * cols + j])
                r += 1
                j += 1

        return "".join(res).rstrip()
