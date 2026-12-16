# Problem: Check if Word Can Be Placed In Crossword
# Approach: Python3 | Strings | Row / Column Matching | O(n*m)
# Source: https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2018_CheckIfWordCanBePlacedInCrossword_Approach2:
    def placeWordInCrossword(self, board: List[List[str]], word: str) -> bool:

        n = len(board)
        m = len(board[0])

        def can_word_fit(arr, word, left_idx, right_idx, cur):

            if len(cur) == 0:
                return True

            # Fit the word left to right
            can_fit = True

            for idx in cur:
                if arr[idx] != word[idx-left_idx]:
                    can_fit = False
                    break

            if can_fit:
                return True

            # Fit right to left

            for idx in cur:
                if arr[idx] != word[right_idx - idx]:
                    return False

            return True

        def check_word_fits(arr, word):
            # Function used to check if word can be fit in particular row / column
            sz = len(arr)
            i = sz-1
            cur = []

            while i >= 0:

                # last index where word could end / start
                right_idx = i
                while i>=0 and (arr[i] == ' ' or arr[i].isalpha()):
                    if arr[i].isalpha():
                        cur.append(i)
                    i-=1

                # start index where word could start / end
                left_idx = i+1

                if (left_idx <= right_idx and (right_idx - left_idx + 1) == len(word) 
                and can_word_fit(arr, word, left_idx, right_idx, cur)):
                    return True

                cur.clear()
                i-=1

            return False

        for i in range(n):
            if check_word_fits(board[i], word):
                return True

        for j in range(m):
            if check_word_fits([board[i][j] for i in range(n)], word):
                return True

        return False
