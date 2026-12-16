# Problem: Stream of Characters
# Approach: 🔥 Reverse the Words, Not Your Brain! Trie + Circular Buffer | Full Dry Run | C++ / Python / Java
# Source: https://leetcode.com/problems/stream-of-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class TrieNode:
    def __init__(self):
        self.children = [None] * 26
        self.isEnd = False


class StreamChecker:

    def __init__(self, words: List[str]):
        self.root = TrieNode()
        self.stream = []  # every letter received so far
        for word in words:
            curr = self.root
            # insert the word in REVERSE order
            for i in range(len(word) - 1, -1, -1):
                idx = ord(word[i]) - ord('a')
                if curr.children[idx] is None:
                    curr.children[idx] = TrieNode()
                curr = curr.children[idx]
            curr.isEnd = True

    # Walk the stream backward, following the reversed-word trie
    def search(self) -> bool:
        curr = self.root
        for i in range(len(self.stream) - 1, -1, -1):
            idx = ord(self.stream[i]) - ord('a')
            if curr.children[idx] is None:
                return False        # no word continues this way
            curr = curr.children[idx]
            if curr.isEnd:
                return True         # a word ends at the newest letter
        return False

    def query(self, letter: str) -> bool:
        self.stream.append(letter)
        # quick reject: no word ends with this letter
        if self.root.children[ord(letter) - ord('a')] is not None:
            return self.search()
        return False
