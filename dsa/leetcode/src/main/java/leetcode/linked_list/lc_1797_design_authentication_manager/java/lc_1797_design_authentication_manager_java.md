<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1797 — Design Authentication Manager

### *Linked Lists · Hash Table, Linked List, Design, Doubly-Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1797** | 🟡 Medium | Hash Table, Linked List, Design, Doubly-Linked List | [`Solution1797_DesignAuthenticationManager.java`](./Solution1797_DesignAuthenticationManager.java) | [Open Problem](https://leetcode.com/problems/design-authentication-manager/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an authentication system that works with authentication tokens. For each session, the user will receive a new authentication token that will expire `timeToLive` seconds after the `currentTime`. If the token is renewed, the expiry time will be **extended** to expire `timeToLive` seconds after the (potentially different) `currentTime`.

Implement the `AuthenticationManager` class:

  * `AuthenticationManager(int timeToLive)` constructs the `AuthenticationManager` and sets the `timeToLive`.
  * `generate(string tokenId, int currentTime)` generates a new token with the given `tokenId` at the given `currentTime` in seconds.
  * `renew(string tokenId, int currentTime)` renews the **unexpired** token with the given `tokenId` at the given `currentTime` in seconds. If there are no unexpired tokens with the given `tokenId`, the request is ignored, and nothing happens.
  * `countUnexpiredTokens(int currentTime)` returns the number of **unexpired** tokens at the given currentTime.



Note that if a token expires at time `t`, and another action happens on time `t` (`renew` or `countUnexpiredTokens`), the expiration takes place **before** the other actions.

**Example 1:**

![](./images/lc_1797_design_authentication_manager_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1797_DesignAuthenticationManager.java`](./Solution1797_DesignAuthenticationManager.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/design-authentication-manager/solutions/3036045/)_

```java
import java.util.*;

public class Solution1797_DesignAuthenticationManager {
    class AuthenticationManager {
    
        public AuthenticationManager(int timeToLive) {
            
        }
        
        public void generate(String tokenId, int currentTime) {
            
        }
        
        public void renew(String tokenId, int currentTime) {
            
        }
        
        public int countUnexpiredTokens(int currentTime) {
            
        }
    }
    
    /**
     * Your AuthenticationManager object will be instantiated and called as such:
     * AuthenticationManager obj = new AuthenticationManager(timeToLive);
     * obj.generate(tokenId,currentTime);
     * obj.renew(tokenId,currentTime);
     * int param_3 = obj.countUnexpiredTokens(currentTime);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1797_DesignAuthenticationManagerTest.java`](../../../../../../test/java/leetcode/linked_list/lc_1797_design_authentication_manager/java/Solution1797_DesignAuthenticationManagerTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
