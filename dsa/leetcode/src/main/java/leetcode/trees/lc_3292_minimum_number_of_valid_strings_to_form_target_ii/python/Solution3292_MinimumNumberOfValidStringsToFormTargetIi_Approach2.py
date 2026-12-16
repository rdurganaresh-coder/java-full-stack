# Problem: Minimum Number of Valid Strings to Form Target II
# Approach: Rolling hash + sliding window + DP: $O(n+\sum l_i)$ solution (With rigorous correctness proof)
# Source: https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2:




    def minValidStrings(self, words: List[str], target: str) -> int:


    # # A less efficient approach using dynamic programming, (only one I can think of right now)
    # # with complexity O(m * n) where n is len(target) and m is the length of longest word in words

    #     for i in range(len(target)):
    #         # To start from i, we should be able to form target[0..i-1] with valid concatenations
    #         # if it is impossible to form any prefix of target that way it is impossible to form
    #         # target that way
    #         if i == 0 or min_valid[i-1] != -1:
    #             start = root
    #             j = i
    #             while j < len(target) and start is not None:
    #                 start = start.get_child(target[j])
    #                 if start is not None:
    #                     # prefix found
    #                     n_valid_suggest = 1 if i==0 else min_valid[i-1] + 1
    #                     if min_valid[j] == -1 or min_valid[j] > n_valid_suggest:
    #                         min_valid[j] = n_valid_suggest
    #                 j += 1
    #             #print(min_valid)
    #         else:
    #             return -1

    #     return min_valid[-1]

    # Attempt 2 using rolling hash, I haven'r checked hint yet

    # Assume that ho rolling hash collision will ever occur.
    # I will use it modulo a 64 bit prime number

    # check the length of longest word in words
        l_l = max([len(word) for word in words])
        # I will use 3 different modulo (3 mersenne primes) 
        # to calculate 3 different rolling hashes all within 64 bit
        modulos = (int(pow(2, 19)-1), int(pow(2, 31)-1) , int(pow(2, 61)-1)) 


        # precalculate 27^l for l from 1 to l_1
        powers_27 = [None]*(l_l + 1)
        powers_27[0] = (1,1,1)
        for i in range(1, l_l + 1):
            (p1, p2, p3) = powers_27[i-1]
            (m1,m2,m3) = modulos
            powers_27[i] = ((p1*27)%m1, (p2*27)%m2, (p3*27)%m3)

        # build a set to add every prefix in words. I will calculate 4 rolling hashes
        # for 4 different modulo
        rolling_hashes = set()
        for word in words:
            rolling_hash = (0,0,0)
            for ch in word:
                (h1, h2, h3) = rolling_hash
                (m1,m2,m3) = modulos
                n_c = ord(ch) - 96
                rolling_hash = ((h1 * 27 + n_c) % m1,(h2 * 27 + n_c) % m2, (h3 * 27 + n_c) % m3)
                rolling_hashes.add(rolling_hash)
        # set window of i to j in target
        # we can add and remove a character from the window and calculate rolling hash of current window 
        # efficiently
        i=0
        min_valid = [0]*len(target)



        # min_valid is the number of valid prefixes that can be concatenated together to form target[0...i]
        window_rolling_hash = (0,0,0)
        (m1,m2,m3) = modulos
        for j in range(len(target)):
            # update window rolling hash after adding target[i] to current window
            h1,h2,h3 = window_rolling_hash
            n_c = ord(target[j]) - 96
            window_rolling_hash = ((h1*27 + n_c)%m1, (h2*27 + n_c)%m2, (h3*27 + n_c)%m3)
            # keep updating i as as long as the window of target[i..j] is not a valid prefix
            while window_rolling_hash not in rolling_hashes and i <= j:
                # advance i to get the window in range
                n_c = ord(target[i]) - 96
                p1,p2,p3 = powers_27[j-i]
                # remove target[i] from the window and update window rolling hash
                (h1,h2,h3) = window_rolling_hash
                window_rolling_hash = (h1 - p1 * n_c + m1)%m1, (h2 - p2 * n_c + m2)%m2, (h3 - p3 * n_c + m3)%m3
                i += 1
            # if i goes beyond j there is no way to build target[0..j] with valid prefixes
            if i > j:
                return -1
            if i==0:
                min_valid[j] = 1
            else:
                min_valid[j] = 1 + min_valid[i-1]
        return min_valid[-1]
