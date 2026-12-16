[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #344 — Reverse String (Python)

## 📖 Problem Statement

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array [in-place](https://en.wikipedia.org/wiki/In-place_algorithm) with `O(1)` extra memory.

**Example 1:**
    
    
    **Input:** s = ["h","e","l","l","o"]
    **Output:** ["o","l","l","e","h"]
    

**Example 2:**
    
    
    **Input:** s = ["H","a","n","n","a","h"]
    **Output:** ["h","a","n","n","a","H"]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is a [printable ascii character](https://en.wikipedia.org/wiki/ASCII#Printable_characters).

---

## 🐍 Python Solutions

**Python tests:** [`Solution0344_ReverseString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0344_reverse_string/Solution0344_ReverseString_Approach1_test.py) · [`Solution0344_ReverseString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0344_reverse_string/Solution0344_ReverseString_Approach2_test.py) · [`Solution0344_ReverseString_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0344_reverse_string/Solution0344_ReverseString_Approach3_test.py)

### 🐍 Python 1: 🚀 Best Optimal Solution | O(n) | Java | C++ | Python | JavaScript. — [`Solution0344_ReverseString_Approach1.py`](./Solution0344_ReverseString_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We are given a **character array `s`** and we must **reverse it in-place**.

Important constraint:

So the best approach is to **swap characters from both ends of the array**.

Example:

After reversing:

---

**⚙️ Approach (Two Pointer Technique)**

We use two pointers:

Steps:

1️⃣ Swap characters at `start` and `end`.

2️⃣ Move pointers inward:

3️⃣ Continue until the pointers meet.

This gradually reverses the array.

---

**Step-by-Step Example**

Start:

Swap:

Array becomes:

---

Move pointers:

Swap:

Array becomes:

---

Move pointers again:

Now pointers meet → stop.

Final result:

---

**⏱️ Complexity Analysis**

**Time Complexity**

We traverse half of the array once.

---

**Space Complexity**

No extra memory is used because we reverse the array **in-place**.

---

**💻 Code**

---

**✅ Key Idea**

Using **two pointers from both ends**, we swap characters until the pointers meet.

This allows us to **reverse the array in-place without extra memory**, making it both **efficient and optimal**.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string/solutions/7652076/)_

```python
class Solution0344_ReverseString_Approach1:
    def reverseString(self, s):

        start = 0
        end = len(s) - 1

        while start <= end:

            s[start], s[end] = s[end], s[start]

            start += 1
            end -= 1
```

### 🐍 Python 2: 🔍 Clear & Simple | 🚀 Beginner-Friendly | ⚡ 100% Efficient | 🧠 Easily Explained — [`Solution0344_ReverseString_Approach2.py`](./Solution0344_ReverseString_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to reverse a string (represented as a list of characters) in-place without using extra space. The most efficient approach is to use two pointers starting from opposite ends and swap characters while moving toward the center. This avoids creating a new array and modifies the original array directly.

**Approach**

We'll use the classic two-pointer technique:
1. **Initialize pointers**: Set left pointer to start (0) and right pointer to end (len-1)
2. **Convergence loop**: Continue while left pointer is less than right pointer
3. **Character swap**: Exchange characters at left and right positions using tuple unpacking
4. **Pointer movement**: Move left pointer forward and right pointer backward
5. **Termination**: Stop when pointers meet or cross (string is fully reversed)

This approach efficiently reverses the string by swapping elements from the outside in, meeting at the center.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the string, as we visit each character exactly once during the swapping process.

- Space complexity: $$O(1)$$
  We only use a constant amount of extra space for the two pointer variables, modifying the array in-place.

_Explanation source: [original post](https://leetcode.com/problems/reverse-string/solutions/7158433/)_

```python
class Solution0344_ReverseString_Approach2:
    def reverseString(self, s: List[str]) -> None:
        left = 0
        right = len(s) - 1

        while left < right:
            s[left], s[right] = s[right], s[left]
            left += 1
            right -= 1
```

### 🐍 Python 3: Two Pointer Solution! — [`Solution0344_ReverseString_Approach3.py`](./Solution0344_ReverseString_Approach3.py)

#### 📝 Explanation

**Intuition**

Basically, we iterate throguh from beginning and the last index at the same time.

---

**Solution Video Link**

**[⭐️ 344. Reverse String video is available from here](https://youtu.be/DjxjkxK0P8A)**

Thank you for your support!

---

**Solution 1**

Using while loop.

**Solution 2**

Using for loop.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading! Other Two Pointer Question.

**[⭐️ 3Sum videos is available from here](https://youtu.be/9HDVSJn3obo)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-string/solutions/8554026/)_

```python
class Solution0344_ReverseString_Approach3:
    def reverseString(self, s: list[str]) -> None:
        left = 0
        right = len(s) - 1

        while left < right:
            s[left], s[right] = s[right], s[left]
            left += 1
            right -= 1

        return s
```
