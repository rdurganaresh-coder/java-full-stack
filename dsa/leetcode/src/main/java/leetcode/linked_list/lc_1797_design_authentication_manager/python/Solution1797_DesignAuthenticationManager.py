# Problem: Design Authentication Manager
# Approach: Easy OrderedDict Solution (Better than Deque) - Amortized O(1)
# Source: https://leetcode.com/problems/design-authentication-manager/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import OrderedDict

class AuthenticationManager:

    def __init__(self, timeToLive: int):
        """Init method to set TTL of auth tokens

        Note: if a token expires at time t, and another action happens on time t (renew or countUnexpiredTokens), the expiration takes place before the other actions
        """
        self.ttl = timeToLive
        ## OrderedDict({ id: expire_time })
        # * inserted in increasing order because time is monotonically increasing
        # * preserves insertion order
        self.store = OrderedDict()

    def evict(self, currentTime: int) -> None:
        """Method to evict expired tokens from token store

        Time Complexity: 
        * Worst case O(k) for one call where k = tokens expiring now
        * Amortized O(1) per-call across all calls since each token is evicted exactly once
        """
        # front of OrderedDict holds the smallest expiry
        # drop everything expired (expiry <= now)
        while self.store:
            token_id = next(iter(self.store))
            if self.store[token_id] > currentTime:
                break
            self.store.popitem(last=False)

    def generate(self, tokenId: str, currentTime: int) -> None:
        """Generates a new token with the given tokenId at the given currentTime in seconds.
        All calls to generate will contain unique values of tokenId
        """
        self.evict(currentTime)
        self.store[tokenId] = currentTime + self.ttl # O(1)

    def renew(self, tokenId: str, currentTime: int) -> None:
        """Renews the unexpired token with the given tokenId at the given currentTime in seconds. If there are no unexpired tokens with the given tokenId, the request is ignored, and nothing happens.
        """
        self.evict(currentTime)
        if tokenId in self.store:
            self.store[tokenId] = currentTime + self.ttl
            self.store.move_to_end(tokenId) # O(1)

    def countUnexpiredTokens(self, currentTime: int) -> int:
        """Returns the number of unexpired tokens at the given currentTime.
        """
        self.evict(currentTime)
        return len(self.store) # O(1)



# Your AuthenticationManager object will be instantiated and called as such:
# obj = AuthenticationManager(timeToLive)
# obj.generate(tokenId,currentTime)
# obj.renew(tokenId,currentTime)
# param_3 = obj.countUnexpiredTokens(currentTime)
