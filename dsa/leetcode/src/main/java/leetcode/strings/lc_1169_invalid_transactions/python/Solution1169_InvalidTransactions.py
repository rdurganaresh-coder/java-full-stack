# Problem: Invalid Transactions
# Approach: Intuitive to understand.
# Source: https://leetcode.com/problems/invalid-transactions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1169_InvalidTransactions:
    def invalidTransactions(self, transactions: List[str]) -> List[str]:
        d = defaultdict(list)  # Mapping of names to their transaction details.
        idx = set()  # Set of indices of possibly invalid transactions.

        for i, x in enumerate(transactions):
            name, time, amount, city = x.split(",")
            time, amount = int(time), int(amount)
            d[name].append((time, city, i))

            # Check if the transaction amount exceeds $1000.
            if amount > 1000:
                idx.add(i)

            # Check for transactions with the same name in different cities within 60 minutes.
            for t, c, j in d[name]:
                if c != city and abs(time - t) <= 60:
                    idx.add(i)
                    idx.add(j)

        # Generate a list of transactions that are possibly invalid.
        return [transactions[i] for i in idx]
