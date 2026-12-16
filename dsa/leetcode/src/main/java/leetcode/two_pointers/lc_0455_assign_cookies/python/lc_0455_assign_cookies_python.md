[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #455 — Assign Cookies (Python)

## 📖 Problem Statement

Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.

Each child `i` has a greed factor `g[i]`, which is the minimum size of a cookie that the child will be content with; and each cookie `j` has a size `s[j]`. If `s[j] >= g[i]`, we can assign the cookie `j` to the child `i`, and the child `i` will be content. Your goal is to maximize the number of your content children and output the maximum number.

**Example 1:**
    
    
    **Input:** g = [1,2,3], s = [1,1]
    **Output:** 1
    **Explanation:** You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3. 
    And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
    You need to output 1.
    

**Example 2:**
    
    
    **Input:** g = [1,2], s = [1,2,3]
    **Output:** 2
    **Explanation:** You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2. 
    You have 3 cookies and their sizes are big enough to gratify all of the children, 
    You need to output 2.
    

**Constraints:**

  * `1 <= g.length <= 3 * 10^4`
  * `0 <= s.length <= 3 * 10^4`
  * `1 <= g[i], s[j] <= 2^31 - 1`



**Note:** This question is the same as [ 2410: Maximum Matching of Players With Trainers.](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution0455_AssignCookies_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0455_assign_cookies/Solution0455_AssignCookies_Approach1_test.py) · [`Solution0455_AssignCookies_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0455_assign_cookies/Solution0455_AssignCookies_Approach2_test.py) · [`Solution0455_AssignCookies_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0455_assign_cookies/Solution0455_AssignCookies_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0455_AssignCookies_Approach1.py`](./Solution0455_AssignCookies_Approach1.py)

```python
class Solution0455_AssignCookies_Approach1:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        g.sort()
        s.sort()
        content_children = 0
        cookie_index = 0
        while cookie_index < len(s) and content_children < len(g):
            if s[cookie_index] >= g[content_children]:
                content_children += 1
            cookie_index += 1
        return content_children
```

### 🐍 Python 2:  [Beats 99.31%🔥] | Using Greedy for Beginners🍪 | Java, Python, C++, JavaScript — [`Solution0455_AssignCookies_Approach2.py`](./Solution0455_AssignCookies_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

We want to satisfy as many children as possible, where each child has a greed factor `g[i]`, and each cookie has a size `s[i]`.
A child will be content only if the cookie's size is **greater than or equal to** their greed.
The greedy approach is to assign the **smallest sufficient cookie** to each child.

---

**🛠️ Approach**

1. Sort both `g` (greed factors) and `s` (cookie sizes).
2. Use two pointers:
   - One for children (`j`)
   - One for cookies (`i`)
3. Traverse through the cookies:
   - If the current cookie satisfies the current child's greed (`s[i] >= g[j]`), assign it and move to the next child (`j++`).
   - Always move to the next cookie (`i++`).
4. The final value of `j` will be the number of content children.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n \log n + m \log m)$$ for sorting `g` and `s`.
- **Space complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/assign-cookies/solutions/6829052/)_

```python
class Solution0455_AssignCookies_Approach2:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        g.sort()
        s.sort()
        i = j = 0

        while i < len(s) and j < len(g):
            if g[j] <= s[i]:
                j += 1
            i += 1

        return j
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution0455_AssignCookies_Approach3.py`](./Solution0455_AssignCookies_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to maximize the number of content children by assigning cookies optimally. The greedy approach is to sort both children's greed factors and cookie sizes, then try to satisfy the least greedy child with the smallest adequate cookie. This minimizes waste and maximizes total assignments.

**Approach**

We'll use a sorted two-pointer greedy matching strategy:
1. **Dual sorting**: Sort both greed factors (g) and cookie sizes (s) in ascending order
2. **Two-pointer initialization**: Start at beginning of both arrays
3. **Greedy matching**: If current cookie satisfies current child, assign it (increment both pointers)
4. **Cookie too small**: If cookie can't satisfy child, try next larger cookie (increment j)
5. **Count assignments**: Track successful cookie-child pairings
6. **Termination**: Stop when either array is exhausted

This approach ensures we use the smallest sufficient cookie for each child.

**Complexity**

- Time complexity: $$O(n \log n + m \log m)$$
  Where n is number of children and m is number of cookies, dominated by sorting both arrays.

- Space complexity: $$O(1)$$
  We use constant extra space (sorting is typically in-place).

_Explanation source: [original post](https://leetcode.com/problems/assign-cookies/solutions/7564535/)_

```python
class Solution0455_AssignCookies_Approach3:
    def findContentChildren(self, g, s):
        g.sort()
        s.sort()
        i = 0
        j = 0
        count = 0

        while i < len(g) and j < len(s):
            if g[i] <= s[j]:
                count += 1
                i += 1
                j += 1
            elif g[i] > s[j]:
                j += 1
            else:
                i += 1

        return count
```
