# Problem: Replace Words
# Approach: Easy Solution | Beats 97% | Python | Java | O(N + S)
# Source: https://leetcode.com/problems/replace-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0648_ReplaceWords_Approach3:
    def add_in_trie(self, trie, word):
        n = trie


        for letter in word:
            if letter not in n:
                n[letter] = {'*' : False}


            n = n[letter]


        n['*'] = True


    def get_replacement(self, trie, word):
        n = trie


        for i in range(len(word)):
            if n['*']:
                return word[0 : i]
            if word[i] not in n:
                break


            n = n[word[i]]


        return word


    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        trie = {'*' : False}
        arr = sentence.split(" ")


        for word in dictionary:
            self.add_in_trie(trie, word)


        for i in range(len(arr)):
            arr[i] = self.get_replacement(trie, arr[i])


        return " ".join(arr)
