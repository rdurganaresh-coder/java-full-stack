[← Back to Stacks & Queues](../../README.md)

# 🧩 #2434 — Using a Robot to Print the Lexicographically Smallest String (Python)

## 📖 Problem Statement

You are given a string `s` and a robot that currently holds an empty string `t`. Apply one of the following operations until `s` and `t` **are both empty** :

  * Remove the **first** character of a string `s` and give it to the robot. The robot will append this character to the string `t`.
  * Remove the **last** character of a string `t` and give it to the robot. The robot will write this character on paper.



Return _the lexicographically smallest string that can be written on the paper._

**Example 1:**
    
    
    **Input:** s = "zza"
    **Output:** "azz"
    **Explanation:** Let p denote the written string.
    Initially p="", s="zza", t="".
    Perform first operation three times p="", s="", t="zza".
    Perform second operation three times p="azz", s="", t="".
    

**Example 2:**
    
    
    **Input:** s = "bac"
    **Output:** "abc"
    **Explanation:** Let p denote the written string.
    Perform first operation twice p="", s="c", t="ba". 
    Perform second operation twice p="ab", s="c", t="". 
    Perform first operation p="ab", s="", t="c". 
    Perform second operation p="abc", s="", t="".
    

**Example 3:**
    
    
    **Input:** s = "bdda"
    **Output:** "addb"
    **Explanation:** Let p denote the written string.
    Initially p="", s="bdda", t="".
    Perform first operation four times p="", s="", t="bdda".
    Perform second operation four times p="addb", s="", t="".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only English lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string/Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1_test.py) · [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string/Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2_test.py) · [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string/Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1.py`](./Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1.py)

```python
class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1:
    def robotWithString(self, s: str) -> str:
        cnt = Counter(s)
        stack = []
        res = []
        minCharacter = "a"
        for c in s:
            stack.append(c)
            cnt[c] -= 1
            while minCharacter != "z" and cnt[minCharacter] == 0:
                minCharacter = chr(ord(minCharacter) + 1)
            while stack and stack[-1] <= minCharacter:
                res.append(stack.pop())
        return "".join(res)
```

### 🐍 Python 2: CPP / JAVA / PYTHON ||🫅Greedy ||👍100% beats ||😊easy to understand — [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2.py`](./Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2.py)

#### 📝 Explanation

**🫅FOR CPP🫅**

**💡 Intuition**

To generate the **lexicographically smallest string**, we can simulate a robot with a stack that either:
1. Pushes the next character from string `s` onto the stack, or
2. Pops from the stack and appends it to the result string `t`.

The key idea is: we pop from the stack only when the top of the stack is less than or equal to the **smallest** character remaining in `s`.

---

**🛠️ Approach**

1. **Count the frequency** of all characters in `s`.
2. Use a **stack** to simulate the robot's temporary storage.
3. Iterate through the string `s`:
   - Push each character onto the stack.
   - Decrement its count in the frequency array.
   - After each push, **check the top of the stack**:
     - If it is ≤ the **smallest remaining character**, pop it and append it to result `t`.
4. After traversing `s`, pop all remaining characters from the stack and append them to `t`.

Helper function `l()` finds the smallest remaining character in `s` by scanning the frequency array.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \cdot 26)$$ (since `l()` scans 26 letters every time)
- **Space Complexity:** $$O(n)$$ for the stack and result string

---

**✅ C++ Code**

---
**🫅FOR JAVA🫅**

**💡 Intuition**

To get the **lexicographically smallest** string using a robot and a stack, the robot can:
- Push the next character from string `s` to the stack.
- Pop from the stack and add it to the result only when the top is less than or equal to the **smallest character left** in `s`.

The idea is to keep track of the smallest character left and make decisions based on that.

---

**🛠️ Approach**

1. **Track frequency** of each character in `s`.
2. Use a **stack** to simulate the robot’s operations.
3. For each character:
   - Push it onto the stack.
   - Reduce its frequency.
   - Check if the top of the stack is ≤ the smallest character still left in `s` (using a helper function).
   - If so, keep popping to the result string `t`.
4. Finally, pop any remaining characters in the stack into `t`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \cdot 26)$$
  (`n` characters, each lookup checks up to 26 letters)

- **Space Complexity:** $$O(n + 26)$$
  (Stack, frequency array, and result string)

---

**✅ Java Code**

---
**🫅FOR PYTHON🫅**

**💡 Intuition**

To get the lexicographically smallest result, we simulate using a robot and a stack (`t` string as output, stack as buffer).
We maintain:
- A frequency count of remaining characters.
- A helper function to know the **smallest remaining character** (`min_char`) at each step.

The key idea is:
- We keep pushing letters onto a stack.
- At each step, if the character on top of the stack is ≤ the smallest character left, we pop from the stack to the result string.

---

**🛠️ Approach**

1. Count frequencies of each character in `s`.
2. Iterate through `s`, pushing characters onto the stack and updating frequencies.
3. After every push, check if the top of the stack is ≤ smallest character left.
   - If yes, pop and append it to the result string.
4. After the loop, flush the stack to the result string.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \cdot 26) = O(n)$$
- **Space Complexity:** $$O(n)$$

---

**✅ Python Code**

_Explanation source: [original post](https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/solutions/6815333/)_

```python
class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach2(object):
    def robotWithString(self, s):
        """
        :type s: str
        :rtype: str
        """
        from collections import Counter

        freq = Counter(s)
        st = []
        res = []

        def min_char(freq):
            for i in range(26):
                ch = chr(ord('a') + i)
                if freq[ch] > 0:
                    return ch
            return 'a'

        for ch in s:
            st.append(ch)
            freq[ch] -= 1
            while st and st[-1] <= min_char(freq):
                res.append(st.pop())

        while st:
            res.append(st.pop())

        return ''.join(res)
```

### 🐍 Python 3: I will give you idea, You Code || Most Easy Explanation + Dry Runs — [`Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3.py`](./Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3.py)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes**

> Just take it easy and give it a read, Here have a Coffee ☕

**Code Explanation**

🔷 PART 1: Initialization

`ans` → This will store the final result string.

`t` → This simulates the stack to temporarily hold characters.

`frq` → A frequency map that counts how many times each character appears in the string s.

🔷 PART 2: Build Frequency Map

This loop initializes the frequency map frq by counting how many times each character appears in the input string s.

🔷 PART 3: Set Starting Smallest Character

`char sml = 'a';`
This variable sml keeps track of the smallest character still left in the unprocessed portion of the string.

Initially, we start checking from 'a'.

🔷 PART 4: Main Loop to Process Characters

This loop iterates over each character in s.

If the current character c is equal to the smallest character left (sml), it is immediately added to the answer ans.

Otherwise, it is pushed into the temporary stack t.

🔷 PART 5: Decrease Frequency and Update Smallest

After using a character c, we decrement its count in the map.

If it’s the last occurrence, we erase it from the map.

Then, we increment sml until we find the next smallest character that still exists in the unprocessed part.

🔷 PART 6: Pop Characters from Temporary Stack

While the stack t is not empty and the top character is smaller than or equal to the current smallest (sml), we pop it and append to ans.

This ensures we don’t leave smaller characters waiting in the stack unnecessarily.

🔷 PART 7: Empty Remaining Stack

After the entire string s is processed, if there are still characters in the stack t, they are added to ans in reverse order (LIFO).

🔷 PART 8: Return the Answer
`return ans;`
Finally, the fully built result string is returned.

**Complexity**

- Time complexity: `O(n+26)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(n + 26)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/solutions/6815528/)_

```python
class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3:
    def robotWithString(self, s: str) -> str:
        from collections import Counter

        ans = []
        t = []
        freq = Counter(s)
        sml = 'a'

        for c in s:
            if c == sml:
                ans.append(c)
            else:
                t.append(c)

            freq[c] -= 1
            if freq[c] == 0:
                del freq[c]

            while sml <= 'z' and sml not in freq:
                sml = chr(ord(sml) + 1)

            while t and t[-1] <= sml:
                ans.append(t.pop())

        while t:
            ans.append(t.pop())

        return ''.join(ans)
```
