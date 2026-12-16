<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1472 — Design Browser History

### *Linked Lists · Array, Linked List, Stack, Design, Doubly-Linked List, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1472** | 🟡 Medium | Array, Linked List, Stack, Design, Doubly-Linked List, Data Stream | [`Solution1472_DesignBrowserHistory.java`](./Solution1472_DesignBrowserHistory.java) | [Open Problem](https://leetcode.com/problems/design-browser-history/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a **browser** of one tab where you start on the `homepage` and you can visit another `url`, get back in the history number of `steps` or move forward in the history number of `steps`.

Implement the `BrowserHistory` class:

  * `BrowserHistory(string homepage)` Initializes the object with the `homepage` of the browser.
  * `void visit(string url)` Visits `url` from the current page. It clears up all the forward history.
  * `string back(int steps)` Move `steps` back in history. If you can only return `x` steps in the history and `steps > x`, you will return only `x` steps. Return the current `url` after moving back in history **at most** `steps`.
  * `string forward(int steps)` Move `steps` forward in history. If you can only forward `x` steps in the history and `steps > x`, you will forward only `x` steps. Return the current `url` after forwarding in history **at most** `steps`.



**Example:**
    
    
    **Input:**
    ["BrowserHistory","visit","visit","visit","back","back","forward","visit","forward","back","back"]
    [["leetcode.com"],["google.com"],["facebook.com"],["youtube.com"],[1],[1],[1],["linkedin.com"],[2],[2],[7]]
    **Output:**
    [null,null,null,null,"facebook.com","google.com","facebook.com",null,"linkedin.com","google.com","leetcode.com"]
    
    **Explanation:**
    BrowserHistory browserHistory = new BrowserHistory("leetcode.com");
    browserHistory.visit("google.com");       // You are in "leetcode.com". Visit "google.com"
    browserHistory.visit("facebook.com");     // You are in "google.com". Visit "facebook.com"
    browserHistory.visit("youtube.com");      // You are in "facebook.com". Visit "youtube.com"
    browserHistory.back(1);                   // You are in "youtube.com", move back to "facebook.com" return "facebook.com"
    browserHistory.back(1);                   // You are in "facebook.com", move back to "google.com" return "google.com"
    browserHistory.forward(1);                // You are in "google.com", move forward to "facebook.com" return "facebook.com"
    browserHistory.visit("linkedin.com");     // You are in "facebook.com". Visit "linkedin.com"
    browserHistory.forward(2);                // You are in "linkedin.com", you cannot move forward any steps.
    browserHistory.back(2);                   // You are in "linkedin.com", move back two steps to "facebook.com" then to "google.com". return "google.com"
    browserHistory.back(7);                   // You are in "google.com", you can move back only one step to "leetcode.com". return "leetcode.com"
    

**Constraints:**

  * `1 <= homepage.length <= 20`
  * `1 <= url.length <= 20`
  * `1 <= steps <= 100`
  * `homepage` and `url` consist of '.' or lower case English letters.
  * At most `5000` calls will be made to `visit`, `back`, and `forward`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1472_DesignBrowserHistory.java`](./Solution1472_DesignBrowserHistory.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I cannot think of a better data structure than dual-linked list to solve this problem.
Looks like DDL is born to solve it.

Update 20240108, removing unused "head", thanks to @gotit.

_Explanation source: [original post](https://leetcode.com/problems/design-browser-history/solutions/674388/)_

```java
import java.util.*;

public class Solution1472_DesignBrowserHistory {
    class ListNode{
        ListNode back;
        String url;
        ListNode forward;
        public ListNode(String url){
            this.url = url;
            back = forward = null;
        }
    }
    
    class BrowserHistory {
    
        ListNode head;
        ListNode current;
    
        public BrowserHistory(String homepage) {
            head = new ListNode(homepage);
            current = head;
        }
        
        public void visit(String url) {
            current.forward = new ListNode(url);
            current.forward.back = current;
            current = current.forward;
        }
        
        public String back(int steps) {
            while(steps>0 && current.back!=null){
                current = current.back;
                steps--;
            }
            return current.url;
        }
        
        public String forward(int steps) {
            while(steps>0 && current.forward!=null){
                current = current.forward;
                steps--;
            }
            return current.url;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1472_DesignBrowserHistoryTest.java`](../../../../../../test/java/leetcode/linked_list/lc_1472_design_browser_history/java/Solution1472_DesignBrowserHistoryTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
