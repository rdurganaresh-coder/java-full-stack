[← Back to Strings](../../README.md)

# 🧩 #38 — Count and Say (Python)

## 📖 Problem Statement

The **count-and-say** sequence is a sequence of digit strings defined by the recursive formula:

  * `countAndSay(1) = "1"`
  * `countAndSay(n)` is the run-length encoding of `countAndSay(n - 1)`.



[Run-length encoding](http://en.wikipedia.org/wiki/Run-length_encoding) (RLE) is a string compression method that works by replacing each maximal group of consecutive identical characters with the concatenation of the length of the group followed by the character itself. For example, to compress the string `"3322251"` we replace `"33"` with `"23"`, replace `"222"` with `"32"`, replace `"5"` with `"15"`, and replace `"1"` with `"11"`. Thus the compressed string becomes `"23321511"`.

Given a positive integer `n`, return _the_`n^th` _element of the**count-and-say** sequence_.

**Example 1:**

**Input:** n = 4

**Output:** "1211"

**Explanation:**
    
    
    countAndSay(1) = "1"
    countAndSay(2) = RLE of "1" = "11"
    countAndSay(3) = RLE of "11" = "21"
    countAndSay(4) = RLE of "21" = "1211"
    

**Example 2:**

**Input:** n = 1

**Output:** "1"

**Explanation:**

This is the base case.

**Constraints:**

  * `1 <= n <= 30`



**Follow up:** Could you solve it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0038_CountAndSay_Approach1_test.py`](../../../../../../test/python/strings/lc_0038_count_and_say/Solution0038_CountAndSay_Approach1_test.py) · [`Solution0038_CountAndSay_Approach2_test.py`](../../../../../../test/python/strings/lc_0038_count_and_say/Solution0038_CountAndSay_Approach2_test.py) · [`Solution0038_CountAndSay_Approach3_test.py`](../../../../../../test/python/strings/lc_0038_count_and_say/Solution0038_CountAndSay_Approach3_test.py)

### 🐍 Python 1: 🔥 AOT VIDEO 🎥: COUNT TITANS!? TATAKAE⚔️ 2 Methods | Non-Anime & Anime Friendly 🔥 — [`Solution0038_CountAndSay_Approach1.py`](./Solution0038_CountAndSay_Approach1.py)

#### 📝 Explanation

> 👀🎥 Check this out for a complete walkthrough – problem, concept, code, complexity, and examples:🏃🏻‍♀️

---

**❓ **“What Do You See, Eren?”**

*(A Count and Say AOT-style Walkthrough)*

---

**🧠 **Problem in Real Words**

You're given a number `n`. Start with `"1"` and say what you *see* in the previous term — describe it using counts.

This is like building a secret Titan message — each one reveals the pattern of the last.

**🎭 **AOT-Style Explanation**

🧍‍♂️ **Levi**: *“Wait, you’re telling me ‘1211’ means one 1, one 2, and two 1s? That’s it? That’s the mission?”*

🧠 **Armin**: *“Yes. It’s called run-length encoding. But we make it fashion.”*

👀 **Jean**: *“So... just stare at numbers and talk about what you see? My grades finally make sense.”*

🪓 **Mikasa**: *“Observe. Count. Say it. No mercy.”*

👨🏻‍💻 **Erwin**: *“Each term *describes* the last. It’s strategy — but for numbers.”*

---

**🧮 **n-wise Breakdown (Visual Steps)**

---

**❓**How would Levi do this?**

➡️ *“Observe. Count each group. Say it out loud. Repeat `n` times.”*

---

**⚔️ **Strategy 1: Brute Yet Clean (Iterative)**

**🔍 **Intuition**

We build the sequence **one step at a time** by describing the previous term., just like how the **Survey Corps** builds a formation — line by line, calculating what's in front based on what they just saw.
No recursion. Just logic, and pure Eren Yeager "keep moving forward" energy.

**🧠 **Step-by-Step Plan**

1. Start with `res = "1"`
2. Loop `n-1` times
3. For each char group, count how many times it repeats
4. Add `count + char` to new string
5. Set `res = new_string`

**💻 Code**

**🧮 **Time & Space Complexity**

> Imagine each term in the sequence as a growing Titan army.
> At `n = 1`, we’ve got 1 Titan.
> At `n = 2`, 11 Titans.
> By `n = 5`, you’re already needing a full squad of Levi clones to manage the count.
> It doesn’t grow linearly — it’s almost like **the Rumbling**. Every step doubles the threat.

- **🕰️ Time Complexity:** `O(2^n)`
  Because every new term almost **doubles in length** (Term 30 is ~4.4K characters long!) — you loop `n` times and rebuild a string up to `2^n` long each time. So yes, it’s exponential — just like how fast Titans start showing up once Eren screams.

- **🧠 Space Complexity:** `O(2^n)`
  Since we only store one term at a time, but that one term can be as long as the entire **Shiganshina district** — space also blows up exponentially.

---

**🧩 **Strategy 2: Recursion**

**🔍 **Intuition**

**[Let recursion handle the “build-up” — we just describe the result of `countAndSay(n-1)`.]**
Why fight manually when you can **let recursion do the marching**?
This is like Zeke just screaming once and letting every previous generation of Titans rise up in order. You call `countAndSay(n)`, which awakens `countAndSay(n-1)`, which summons `countAndSay(n-2)`...
Until finally, the base case wakes up — the **Founding Titan** of strings: `"1"`.

**🔥 Anime Twist**

📢 **Zeke**: *“We’re going back to the past... to understand the future.”*
🧠 **Armin**: *“Let recursion guide us.”*

**💻 Code**

javascript []
var countAndSay = function(n) {
    if (n === 1) return "1";

    const prev = countAndSay(n - 1);
    let res = "", i = 0;

    while (i < prev.length) {
        let count = 1;
        while (i + 1 < prev.length && prev[i] === prev[i + 1]) {
            i++;
            count++;
        }
        res += count + prev[i];
        i++;
    }

    return res;
};
```

**🧮 **Time & Space Complexity**

- **🕰️ Time Complexity:** `O(2^n)`
  Even though recursion looks fancy, you still process each string of length `2^n`. So yeah, Zeke’s method is cool, but you still gotta face the full Rumbling.

- **🧠 Space Complexity:** `O(n + 2^n)`
  - `O(n)` for the recursive **call stack** (each generation of Titan rising)
  - `O(2^n)` for building the string at each level — because memory doesn’t scale with your screaming power.

> 🎤 “Recursion is elegant, but the Rumbling doesn’t care about elegance. It just keeps going.”

---

**🎬 **Final Wrap-Up (AOT Style)**

💥 **Eren**: *“Every term builds on the last. Just like us. We move forward — by counting and saying what we’ve seen.”*

🧼 **Levi**: *“Tch. If you mess this up, go clean the walls.”*

🧠 **Armin**: *“Simple logic. Deep recursion. Just like war strategies.”*

---

**KEEP CODING! ⚔️💥**

**PLEASE UPVOTE! 💪🏻🔥**

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6661708/)_

```python
class Solution0038_CountAndSay_Approach1:
    def countAndSay(self, n: int) -> str:
        res = "1"
        for _ in range(n - 1):
            temp, i = "", 0
            while i < len(res):
                count = 1
                while i + 1 < len(res) and res[i] == res[i + 1]:
                    i += 1
                    count += 1
                temp += str(count) + res[i]
                i += 1
            res = temp
        return res
```

### 🐍 Python 2: 🔥BEATS 💯%🎯 | 2 : Approach For loop & REC|✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PY | DART — [`Solution0038_CountAndSay_Approach2.py`](./Solution0038_CountAndSay_Approach2.py)

#### 📝 Explanation

---
---

-----

Approach 1 (For Loop)
---
-----

**💡 Intuition**

The *Count and Say* sequence is a recursive sequence of digit strings where each term describes the previous one.
The base case is `"1"`, and from there, each new string is constructed by reading off the digits of the previous string, counting the number of digits in groups of the same digit.

For example:
- `1` → one 1 → `"11"`
- `11` → two 1s → `"21"`
- `21` → one 2, then one 1 → `"1211"`
- and so on...

This resembles a **run-length encoding** strategy applied recursively.

---

**🛠️ Approach**

1. Start from the base case: `"1"`.
2. Iterate `n - 1` times:
   - In each iteration, build the new string by reading and encoding the current string.
3. To construct the next string:
   - Count consecutive occurrences of the same digit.
   - Append `<count><digit>` to the result.
4. Repeat until the nth term is generated.

---

**⏱️ Complexity**

- **Time Complexity**:
  $$O(2^n)$$
  This is because each term approximately doubles in size compared to the previous term (though not exactly). Therefore, constructing each term takes time proportional to its length, and the final term is roughly of length \( O(2^n) \).

- **Space Complexity**:
  $$O(2^n)$$
  For the same reason: we store and build a string that grows exponentially.

---

**✅ Code Implementations**

----

----

**Approach (recursion)**

---
Here’s a complete, well-structured explanation for the recursive version of the **Count and Say** problem, including the **intuition**, **approach**, **complexity**, and **Dart** implementation you've provided.

---

**💡 Intuition**

The problem is asking us to generate the *n-th term* in the Count and Say sequence. Each term describes the previous term by counting consecutive digits. This naturally hints at a **recursive solution**, where each term depends directly on the term before it.

The base case is `"1"`, and each subsequent term is a "verbal description" of the digits in the previous term. This makes recursion a good fit since you can build from the base case up to the desired term.

---

**🛠️ Approach**

**Step-by-step**

1. **Base Case**:
   If `n == 1`, return `"1"`.

2. **Recursive Call**:
   Recursively get the `(n-1)`th term.

3. **Run-Length Encoding (RLE)**:
   Use a helper function to process the string and count consecutive occurrences of each digit. Append the count and digit to build the current term.

4. **Return Result**:
   Return the encoded string as the n-th term.

**RLE Logic in Detail**

- Traverse the input string `s`.
- Keep track of a group of identical digits.
- When the digit changes, append the count and digit to the result.
- At the end, append the final group.

---

**⏱️ Complexity**

- **Time Complexity**:
  $$O(2^n)$$
  Because each string approximately doubles in size from the previous term, and we compute RLE for each one recursively, the total time is exponential in `n`.

- **Space Complexity**:
  $$O(2^n)$$
  Due to recursive call stack and the exponential growth in string size, space also grows exponentially.

---

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6662478/)_

```python
class Solution0038_CountAndSay_Approach2:
    def countAndSay(self, n: int) -> str:
        result = "1"
        for _ in range(n - 1):
            result = self.describe(result)
        return result

    def describe(self, s: str) -> str:
        result = []
        count = 1

        for i in range(1, len(s)):
            if s[i] == s[i - 1]:
                count += 1
            else:
                result.append(f"{count}{s[i - 1]}")
                count = 1

        result.append(f"{count}{s[-1]}")
        return "".join(result)
```

### 🐍 Python 3: ✅Simple Iterative Solution✨| Hints 💡| Java | C++ | Python | — [`Solution0038_CountAndSay_Approach3.py`](./Solution0038_CountAndSay_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Have you noticed Counting Streak Pattern HERE?

**Hints**

These will drive you to solve.
<!-- Describe your approach to solving the problem. -->
<details> <summary><strong>Hint 1 - What is this question asking?</strong></summary> The problem is asking you to find the <strong>n-th line in the "count and say" sequence</strong>. Imagine you're reading a line out loud and describing what you see — that's what "count and say" means. ✅ And yes — you can solve this using a loop! </details> <details> <summary><strong>Hint 2 - What should you do in each step?</strong></summary> Look at the current string, and <strong>count how many times each digit appears in a row</strong>. For example: - If the string is `"111"`, you'd say `"31"` → three 1s. - If it's `"221"`, you'd say `"22"` (two 2s), then `"11"` (one 1), so the result is `"2211"`. You count and build the new string as you go! </details> <details> <summary><strong>Hint 3 - Don’t forget the last group!</strong></summary> At the end of your loop, make sure to <strong>save the last counted group</strong>. It's easy to forget because there's no "new number" after it to trigger the save. Just remember: after the loop, store what’s left! </details> <details> <summary><strong>Hint 4 - Keep going until you reach n</strong></summary> Now take the string you just built, and <strong>use it as the starting point for the next round</strong>. Repeat the process until you’ve done this `n` times. You’re basically building the next sentence from the previous one, again and again! </details>
<details>
  <summary><strong> Hint 5 - What should you return?</strong></summary>
return curr which stores n-1 th result.
 Its the n-th term of the count-and-say sequence.
</details>

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Was this useful? An upvote would be appreciated!**

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6661672/)_

```python
class Solution0038_CountAndSay_Approach3:
    def countAndSay(self, n: int) -> str:
        curr = "1"
        if n == 1:
            return curr
        for _ in range(2, n + 1):
            sb = []
            cnt = 1
            ele = curr[0]
            for j in range(1, len(curr)):
                if curr[j] == ele:
                    cnt += 1
                else:
                    sb.append(str(cnt))
                    sb.append(ele)
                    ele = curr[j]
                    cnt = 1
            sb.append(str(cnt))
            sb.append(ele)
            curr = ''.join(sb)
        return curr
```
