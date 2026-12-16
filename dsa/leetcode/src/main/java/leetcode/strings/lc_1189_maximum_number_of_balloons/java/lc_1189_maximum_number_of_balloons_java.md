<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1189 — Maximum Number of Balloons

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1189** | 🟢 Easy | Hash Table, String, Counting | [`Solution1189_MaximumNumberOfBalloons_Approach1.java`](./Solution1189_MaximumNumberOfBalloons_Approach1.java) · [`Solution1189_MaximumNumberOfBalloons_Approach2.java`](./Solution1189_MaximumNumberOfBalloons_Approach2.java) · [`Solution1189_MaximumNumberOfBalloons_Approach3.java`](./Solution1189_MaximumNumberOfBalloons_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-balloons/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `text`, you want to use the characters of `text` to form as many instances of the word **"balloon"** as possible.

You can use each character in `text` **at most once**. Return the maximum number of instances that can be formed.

**Example 1:**

**![](./images/lc_1189_maximum_number_of_balloons_img1.jpg)**
    
    
    **Input:** text = "nlaebolko"
    **Output:** 1
    

**Example 2:**

**![](./images/lc_1189_maximum_number_of_balloons_img2.jpg)**
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Maximum Number of Balloons || Hash Table || Frequency Array ||  Beats 100% — [`Solution1189_MaximumNumberOfBalloons_Approach1.java`](./Solution1189_MaximumNumberOfBalloons_Approach1.java)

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

```java
import java.util.*;

public class Solution1189_MaximumNumberOfBalloons_Approach1 {
public:
    int maxNumberOfBalloons(string t) {
        int f[5] = {0};
        string s = "balon";

        for (uint32_t ch : t)
            for (int i = 0; i < 5; i++)
                f[i] += !(ch ^ s[i]);

        return min({f[0], f[1], f[2] >> 1, f[3] >> 1, f[4]});
    }
};
```

### 💡 Approach 2: 3 Approaches (Brute force→ Better → Optimal) | Optimized Time & Space Solutions — [`Solution1189_MaximumNumberOfBalloons_Approach2.java`](./Solution1189_MaximumNumberOfBalloons_Approach2.java)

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

```java
import java.util.*;

public class Solution1189_MaximumNumberOfBalloons_Approach2 {
    public int maxNumberOfBalloons(String text) {
        char[] arr = text.toCharArray();
        int ans = 0;

        while (true) {
            String word = "balloon";

            for (char c : word.toCharArray()) {
                boolean found = false;

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == c) {
                        arr[i] = '#';
                        found = true;
                        break;
                    }
                }

                if (!found) return ans;
            }

            ans++;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1189_MaximumNumberOfBalloons_Approach3.java`](./Solution1189_MaximumNumberOfBalloons_Approach3.java)

```java
import java.util.*;

public class Solution1189_MaximumNumberOfBalloons_Approach3 {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> balloon = new HashMap<>();
        HashMap<Character, Integer> countText = new HashMap<>();
        
        char[] balloonArray = "balloon".toCharArray();
        
        for (char c : balloonArray) {
            if (balloon.containsKey(c)) {
                balloon.put(c,balloon.get(c)+1);
            } else {
                balloon.put(c,1);
            }
        }
        
        char[] countTextArray = text.toCharArray();
        
        for (char c : countTextArray) {
            if (countText.containsKey(c)) {
                countText.put(c,countText.get(c)+1);
            } else {
                countText.put(c,1);
            }
        }
        
        int res = text.length();
        for (Character c : balloon.keySet()) {
            res = Math.min(res,countText.getOrDefault(c,0) / balloon.get(c));
        }
    
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1189_MaximumNumberOfBalloons_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1189_maximum_number_of_balloons/java/Solution1189_MaximumNumberOfBalloons_Approach1Test.java)
- [`Solution1189_MaximumNumberOfBalloons_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1189_maximum_number_of_balloons/java/Solution1189_MaximumNumberOfBalloons_Approach2Test.java)
- [`Solution1189_MaximumNumberOfBalloons_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1189_maximum_number_of_balloons/java/Solution1189_MaximumNumberOfBalloons_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
