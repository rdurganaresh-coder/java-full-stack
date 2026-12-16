[← Back to Strings](../../README.md)

# 🧩 #1189 — Maximum Number of Balloons (Python)

## 📖 Problem Statement

Given a string `text`, you want to use the characters of `text` to form as many instances of the word **"balloon"** as possible.

You can use each character in `text` **at most once**. Return the maximum number of instances that can be formed.

**Example 1:**

**![](../java/images/lc_1189_maximum_number_of_balloons_img1.jpg)**
    
    
    **Input:** text = "nlaebolko"
    **Output:** 1
    

**Example 2:**

**![](../java/images/lc_1189_maximum_number_of_balloons_img2.jpg)**
    
    
    **Input:** text = "loonbalxballpoon"
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** text = "leetcode"
    **Output:** 0
    

**Constraints:**

  * `1 <= text.length <= 10^4`
  * `text` consists of lower case English letters only.



**Note:** This question is the same as [ 2287: Rearrange Characters to Make Target String.](https://leetcode.com/problems/rearrange-characters-to-make-target-string/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution1189_MaximumNumberOfBalloons_Approach1_test.py`](../../../../../../test/python/strings/lc_1189_maximum_number_of_balloons/Solution1189_MaximumNumberOfBalloons_Approach1_test.py) · [`Solution1189_MaximumNumberOfBalloons_Approach2_test.py`](../../../../../../test/python/strings/lc_1189_maximum_number_of_balloons/Solution1189_MaximumNumberOfBalloons_Approach2_test.py) · [`Solution1189_MaximumNumberOfBalloons_Approach3_test.py`](../../../../../../test/python/strings/lc_1189_maximum_number_of_balloons/Solution1189_MaximumNumberOfBalloons_Approach3_test.py)

### 🐍 Python 1: Maximum Number of Balloons || Hash Table || Frequency Array ||  Beats 100% — [`Solution1189_MaximumNumberOfBalloons_Approach1.py`](./Solution1189_MaximumNumberOfBalloons_Approach1.py)

#### 📝 Explanation

**Intuition**

Forming the word $“balloon”$ only requires us  to count the occurrences of the characters:
 - $“a”$, $“b”$, $“l”$, $“o”$, and $“n”$ in the $text$ string.

 <div align=center>

</div>

 ---

 Since each  $“balloon”$ needs two $“l's”$ and two $“o's”$:

 - To find the possible word $“balloon”$ instances we can form,
 - We divide the counts of $“l”$ and $“o”$ by $2$.

 <div align=center>

</div>

---
 Returning the $minimum~value$ among the counts of $“a”$, $“b”$, $“l”$, $“o”$, and $“n”$ will give the maximum number of words that can be formed.

 <div align=center>

</div>

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-balloons/solutions/8350078/)_

```python
class Solution1189_MaximumNumberOfBalloons_Approach1:
    def maxNumberOfBalloons(self, text: str) -> int:
        f = Counter(text)
        return min(f["b"], f["a"], f["l"] >> 1, f["o"] >> 1, f["n"])
```

### 🐍 Python 2: 3 Approaches (Brute force→ Better → Optimal) | Optimized Time & Space Solutions — [`Solution1189_MaximumNumberOfBalloons_Approach2.py`](./Solution1189_MaximumNumberOfBalloons_Approach2.py)

#### 📝 Explanation

**✔ Method 1️⃣: Brute Force / Simulation**

---

**Idea**

We try to form the word `"balloon"` again and again from the given string.

For each attempt, we search every required character one by one and mark it as used.
If at any point a required character is missing, we stop.

It’s straightforward but inefficient because we repeatedly scan the string.

---

**Approach**

**Step 1: Start forming words**

* Initialize `ans = 0`
* Target word = `"balloon"`

---

**Step 2: Try to build one full word**

For each character in `"balloon"`:

* Scan the whole string
* Find a matching unused character
* Mark it as used

---

**Step 3: If successful**

* If all characters are found → one `"balloon"` formed
* Increase `ans`

---

**Step 4: Stop condition**

* If any character is missing → return `ans`

---

**Why it works**

We are directly simulating the construction of the word using available characters.

> Each successful full match = 1 valid `"balloon"`

---

**Solution**

**Complexity Analysis**

**⏱ Time Complexity: **O(n²)**

* For every `"balloon"` attempt, we scan the full string multiple times
* Repeated searching causes quadratic behavior

---

**💾 Space Complexity: **O(1)**

* Only modifies input / uses small extra variables

---

**Key Insight**

We are repeatedly scanning the same string again and again.
This is the main inefficiency that we’ll fix in the next method using counting.

---

**🟡 Method 2️⃣: Counting Required Characters**

---

**Idea**

Instead of repeatedly searching characters in the string, we directly count how many times each required letter appears.

The word `"balloon"` needs:

* b → 1
* a → 1
* l → 2
* o → 2
* n → 1

So we just count these letters and compute how many full words we can form.

---

**Approach**

**Step 1: Initialize counters**

* Create variables for: `b, a, l, o, n`
* Start all at `0`

---

**Step 2: Count characters once**

* Traverse the string once
* Increase counters for required letters only

---

**Step 3: Adjust repeated letters**

* `l` and `o` appear twice in `"balloon"`
* So divide them by `2`

---

**Step 4: Compute answer**

* Take minimum among all required counts

---

**Why it works**

A valid `"balloon"` requires all characters in fixed proportions.

> The limiting character decides how many full words can be formed.

---

**Solution**

---

**Complexity Analysis**

**⏱ Time Complexity: **O(n)**

* Single traversal of the string

---

**💾 Space Complexity: **O(1)**

* Only fixed variables are used

---

**Key Insight**

- We removed repeated searching and directly counted required characters in one pass.

- Still, we are manually tracking variables — next optimization removes even that.

---

**🟢 Method 3️⃣: Optimal — Frequency Array**

---

**Idea**

Instead of tracking variables manually, we use a frequency array of size 26.

This stores counts of all lowercase letters in one place.

Then we only pick the required letters for `"balloon"` and compute the answer.

---

**Approach**

**Step 1: Create frequency array**

* Initialize `count[26] = 0`
* Each index represents a letter `a → z`

---

**Step 2: Count all characters**

* Traverse string once
* Increase frequency for each character

---

**Step 3: Extract required values**

* b, a, l, o, n from the array
* Divide `l` and `o` by 2

---

**Step 4: Compute result**

* Take minimum of required frequencies

---

**Why it works**

We store full character information once, then extract only what we need.

> The limiting character frequency determines the answer.

---

**Solution**

---

**Complexity Analysis**

**⏱ Time Complexity: **O(n)**

* Single pass through the string

---

**💾 Space Complexity: **O(1)**

* Fixed array of size 26

---

**Key Insight**

We generalize the solution:

> Instead of tracking specific variables, use a full frequency map and extract only what you need.

This makes the solution reusable for any similar character-counting problem.

---

**💬 Final Feedback**

* Method 1 builds intuition via simulation but is slow (**O(n²)**).
* Method 2 improves by tracking only required characters (**O(n)**).
* Method 3 is the cleanest and most scalable using frequency arrays (**O(n), O(1)**).

**If you have any questions or need further clarification, feel free to drop a comment!**

---
**👉 [Follow](https://leetcode.com/u/BijoySingh7/) *me for more clean and structured problem-solving approaches.**

**⬆️ Upvote if it helps ⬆️**

----

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-balloons/solutions/8350204/)_

```python
class Solution1189_MaximumNumberOfBalloons_Approach2:
    def maxNumberOfBalloons(self, text):
        text = list(text)
        ans = 0

        while True:
            word = list("balloon")

            for c in word:
                found = False

                for i in range(len(text)):
                    if text[i] == c:
                        text[i] = '#'
                        found = True
                        break

                if not found:
                    return ans

            ans += 1
```

### 🐍 Python 3: Count freq->Py 1-liner|beats 100% — [`Solution1189_MaximumNumberOfBalloons_Approach3.py`](./Solution1189_MaximumNumberOfBalloons_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains how to implement both C++ & Py3 1-liner efficiently. there are the English sound track & subtitles; please turn on if necessary]
**📺 Video Explanation**

Easy question.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare the array `freq[26]={0}`
2. let `freq[c-'a']++` for c in text
3. return `min({freq[0], freq[1], freq['l'-'a']>>1, freq['o'-'a']>>1, freq['n'-'a']})`. It's to note `>>1` has the effect like `/2` in C/C++ for ints.
4. Py3 uses `Counter` & is a 1-liner.
5. Add a video for explanatation.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26)$
**Code C++ 0ms**

**Py3 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-balloons/solutions/8350164/)_

```python
class Solution1189_MaximumNumberOfBalloons_Approach3:
    def maxNumberOfBalloons(self, text: str) -> int:
        return min((f:=Counter(text))['a'], f['b'], f['l']//2, f['o']//2, f['n'] )
```
