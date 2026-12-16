[← Back to Linked Lists](../../README.md)

# 🧩 #1797 — Design Authentication Manager (Python)

## 📖 Problem Statement

There is an authentication system that works with authentication tokens. For each session, the user will receive a new authentication token that will expire `timeToLive` seconds after the `currentTime`. If the token is renewed, the expiry time will be **extended** to expire `timeToLive` seconds after the (potentially different) `currentTime`.

Implement the `AuthenticationManager` class:

  * `AuthenticationManager(int timeToLive)` constructs the `AuthenticationManager` and sets the `timeToLive`.
  * `generate(string tokenId, int currentTime)` generates a new token with the given `tokenId` at the given `currentTime` in seconds.
  * `renew(string tokenId, int currentTime)` renews the **unexpired** token with the given `tokenId` at the given `currentTime` in seconds. If there are no unexpired tokens with the given `tokenId`, the request is ignored, and nothing happens.
  * `countUnexpiredTokens(int currentTime)` returns the number of **unexpired** tokens at the given currentTime.



Note that if a token expires at time `t`, and another action happens on time `t` (`renew` or `countUnexpiredTokens`), the expiration takes place **before** the other actions.

**Example 1:**

![](../java/images/lc_1797_design_authentication_manager_img1.png)
    
    
    **Input**
    ["AuthenticationManager", "renew", "generate", "countUnexpiredTokens", "generate", "renew", "renew", "countUnexpiredTokens"]
    [[5], ["aaa", 1], ["aaa", 2], [6], ["bbb", 7], ["aaa", 8], ["bbb", 10], [15]]
    **Output**
    [null, null, null, 1, null, null, null, 0]
    
    **Explanation**
    AuthenticationManager authenticationManager = new AuthenticationManager(5); // Constructs the AuthenticationManager with timeToLive = 5 seconds.
    authenticationManager.renew("aaa", 1); // No token exists with tokenId "aaa" at time 1, so nothing happens.
    authenticationManager.generate("aaa", 2); // Generates a new token with tokenId "aaa" at time 2.
    authenticationManager.countUnexpiredTokens(6); // The token with tokenId "aaa" is the only unexpired one at time 6, so return 1.
    authenticationManager.generate("bbb", 7); // Generates a new token with tokenId "bbb" at time 7.
    authenticationManager.renew("aaa", 8); // The token with tokenId "aaa" expired at time 7, and 8 >= 7, so at time 8 the renew request is ignored, and nothing happens.
    authenticationManager.renew("bbb", 10); // The token with tokenId "bbb" is unexpired at time 10, so the renew request is fulfilled and now the token will expire at time 15.
    authenticationManager.countUnexpiredTokens(15); // The token with tokenId "bbb" expires at time 15, and the token with tokenId "aaa" expired at time 7, so currently no token is unexpired, so return 0.
    

**Constraints:**

  * `1 <= timeToLive <= 10^8`
  * `1 <= currentTime <= 10^8`
  * `1 <= tokenId.length <= 5`
  * `tokenId` consists only of lowercase letters.
  * All calls to `generate` will contain unique values of `tokenId`.
  * The values of `currentTime` across all the function calls will be **strictly increasing**.
  * At most `2000` calls will be made to all functions combined.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1797_DesignAuthenticationManager_test.py`](../../../../../../test/python/linked_list/lc_1797_design_authentication_manager/Solution1797_DesignAuthenticationManager_test.py)

### 🐍 Python 1: Easy OrderedDict Solution (Better than Deque) - Amortized O(1) — [`Solution1797_DesignAuthenticationManager.py`](./Solution1797_DesignAuthenticationManager.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Time is monotonically increasing, so if we can use a data structure that sorts based on insertion order (insertion order = expiry order) and has the following properties:
* O(1) lookup
* O(1) pop from front
* O(1) insert to end
* O(1) shift to end <-- IMPORTANT

Then, we can produce a solution that is effectively O(1) for each call.

That data structure is an `OrderedDict`, and it is better suited for this problem than a `deque` because it can shift any key:value pair at any position to the end of the ordered structure.

**Approach**

<!-- Describe your approach to solving the problem. -->
Store { tokenId -> expiry time } in an `OrderedDict`, kept in increasing-expiry order.

At the start of every operation, we call `evict()` to evict expired tokens from the OrderedDict
* pop from the front (smallest expiry) while expiry <= currentTime
* iterate until we find first live token (not expired) -- this is a cheap operation because expired tokens form a `contiguous block` at the front of the `OrderedDict`

**Operations Include:**
1. `generate()` appends (lands at the end with the largest expiry).
2. `renew()` updates the value and calls `OrderedDict.move_to_end()` to keep the sort order correct (this is now the last token to expire).
3. `countUnexpiredTokens()` just returns the length of OrderedDict, because after `evict()`, it represents the total live token count.

This is amortized O(1) with occasional O(k) eviction spikes when many tokens expire at once.

**Complexity**

Time complexity:
* Amortized O(1) per-call over all calls (each token evicted exactly once).
* Worst case = O(k) when k tokens expire on the same call.

Space complexity:
* O(K) where K = number of unexpired auth tokenIds.

_Explanation source: [original post](https://leetcode.com/problems/design-authentication-manager/solutions/8397106/)_

```python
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
```
