<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3582 — Generate Tag for Video Caption

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3582** | 🟢 Easy | String, Simulation | [`Solution3582_GenerateTagForVideoCaption_Approach1.java`](./Solution3582_GenerateTagForVideoCaption_Approach1.java) · [`Solution3582_GenerateTagForVideoCaption_Approach2.java`](./Solution3582_GenerateTagForVideoCaption_Approach2.java) · [`Solution3582_GenerateTagForVideoCaption_Approach3.java`](./Solution3582_GenerateTagForVideoCaption_Approach3.java) | [Open Problem](https://leetcode.com/problems/generate-tag-for-video-caption/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `caption` representing the caption for a video.

The following actions must be performed **in order** to generate a **valid tag** for the video:

  1. **Combine all words** in the string into a single _camelCase string_ prefixed with `'#'`. A _camelCase string_ is one where the first letter of all words _except_ the first one is capitalized. All characters after the first character in **each** word must be lowercase.

  2. **Remove** all characters that are not an English letter, **except** the first `'#'`.

  3. **Truncate** the result to a maximum of 100 characters.




Return the **tag** after performing the actions on `caption`.

**Example 1:**

**Input:** caption = "Leetcode daily streak achieved"

**Output:** "#leetcodeDailyStreakAchieved"

**Explanation:**

The first letter for all words except `"leetcode"` should be capitalized.

**Example 2:**

**Input:** caption = "can I Go There"

**Output:** "#canIGoThere"

**Explanation:**

The first letter for all words except `"can"` should be capitalized.

**Example 3:**

**Input:** caption = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"

**Output:** "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"

**Explanation:**

Since the first word has length 101, we need to truncate the last two letters from the word.

**Constraints:**

  * `1 <= caption.length <= 150`
  * `caption` consists only of English letters and `' '`.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% || Very Easy Solution || Beginner Friendly — [`Solution3582_GenerateTagForVideoCaption_Approach1.java`](./Solution3582_GenerateTagForVideoCaption_Approach1.java)

#### 📝 Explanation

**Intuition**

The goal is to convert a caption into a tag that starts with #, similar to hashtags or camelCase formatting. The first word starts with a lowercase letter, and every following word starts with an uppercase letter. The tag is cut off at 100 characters.

**Approach**

1. Trim the caption to remove leading/trailing spaces.
2. If the caption is empty, return "#".
3. Split the caption into words.
4. Convert the first word to all lowercase, but keep the first letter lowercase explicitly and add "#" in front.
5. Convert the rest of the words with the first letter uppercase and the rest lowercase.
6. Join everything together and trim to 100 characters.

**Complexity**

- Time complexity:
O(n*n) — where n is the total number of characters in the caption.

- Space complexity:
O(n) — storing intermediate words and the final result.

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/6845630/)_

```java
import java.util.*;

public class Solution3582_GenerateTagForVideoCaption_Approach1 {
    public String generateTag(String caption) {
        if (caption.trim().isEmpty()) return "#";

        String[] arr = caption.trim().split("\\s+");
        String res = "#";

        String first_word = arr[0];
        first_word = first_word.substring(0, 1).toLowerCase() +
                     (first_word.length() > 1 ? first_word.substring(1).toLowerCase() : "");
        res += first_word;

        for (int i = 1; i < arr.length; i++) {
            String w = arr[i];
            if (w.isEmpty()) continue;
            w = w.substring(0, 1).toUpperCase() +
                (w.length() > 1 ? w.substring(1).toLowerCase() : "");
            res += w;
            if (res.length() >= 100) break;
        }

        return res.length() > 100 ? res.substring(0, 100) : res;
    }
}
```

### 💡 Approach 2: Easiest Solution Java  — [`Solution3582_GenerateTagForVideoCaption_Approach2.java`](./Solution3582_GenerateTagForVideoCaption_Approach2.java)

#### 📝 Explanation

**Intuition**

The goal is to generate a hashtag from a caption by:

Removing extra spaces

Capitalizing each word in camelCase style

Prefixing the result with #

Ensuring the final hashtag length does not exceed 100 characters

My first thought was:

Split the caption into words

Append characters carefully while tracking length

Stop once the hashtag reaches the allowed limit

**Approach**

Trim the caption to remove leading and trailing spaces.

If the caption becomes empty, return "#" immediately.

Split the caption using \\s+ to handle multiple spaces safely.

Initialize a StringBuilder with "#".

Process the first word:

Convert its first character to lowercase

Append the remaining characters in lowercase

Ensure length does not exceed 100

Process remaining words:

Capitalize the first character of each word

Append the rest in lowercase

Before appending, check if adding the word would exceed the limit

If the length limit is reached during construction, return the current hashtag.

Return the final generated hashtag.

**Complexity**

Time Complexity
Splitting the caption and iterating over words: O(n)
where n is the length of the caption.

Space Complexity
Array of words and StringBuilder: O(n)

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/7432240/)_

```java
import java.util.*;

public class Solution3582_GenerateTagForVideoCaption_Approach2 {
    public String generateTag(String caption) {
        caption=caption.trim();
        if(caption.length()==0) return "#";
        String arr[]=caption.split("\\s+");
        StringBuilder sb=new StringBuilder("#");
        sb.append(Character.toLowerCase(arr[0].charAt(0)));
        if(arr[0].length()<100){
        sb.append(arr[0].substring(1).toLowerCase());
        }
        else{
            sb.append(arr[0].substring(1,99).toLowerCase());
            return sb.toString();
        }
        for(int i=1;i<arr.length;i++){
            sb.append(Character.toUpperCase(arr[i].charAt(0)));
            if((sb.length()+arr[i].length())<101){
                sb.append(arr[i].substring(1).toLowerCase());
            }
            else{
                sb.append(arr[i].substring(1,101-sb.length()).toLowerCase());
                return sb.toString();
            }
        }
        return sb.toString();
    }
}
```

### 💡 Approach 3: look at my solution — [`Solution3582_GenerateTagForVideoCaption_Approach3.java`](./Solution3582_GenerateTagForVideoCaption_Approach3.java)

#### 📝 Explanation

**Intuition**

StringBuilder use kiya kyunki:

String concatenation efficient ho

Result ke start me # add kiya

Caption ko " " se split kiya

Har word ke liye:

Empty ho → skip

Word ko lowercase me convert kiya

Agar first word hai → directly add

Otherwise → first character uppercase + rest lowercase

End me:

Agar length > 100 → substring(0, 100)

Final string return

**approach**

Hume ek video tag banana hai jo:

camelCase format me ho

sirf English letters rakhe

max 100 characters ka ho

Isliye:

Caption ko words me todna padega

First word ko lowercase rakhna hoga

Baaki words ka first letter uppercase

Sab words ko ek string me jodna hoga

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/7431583/)_

```java
import java.util.*;

public class Solution3582_GenerateTagForVideoCaption_Approach3 {
    public String generateTag(String caption) {
        StringBuilder sb=new StringBuilder();
        sb.append("#");
        String[] word=caption.split(" ");
        int is=1;
        for(String w:word){
            if(w.length()==0){
                continue;
            }
            w=w.toLowerCase();
            if(is==1){
                sb.append(w);
                is=0;
            }
            else{
                sb.append(Character.toUpperCase(w.charAt(0)));
                sb.append(w.substring(1));
            }
        }
        if(sb.length()>100){
            return sb.substring(0,100);
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3582_GenerateTagForVideoCaption_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3582_generate_tag_for_video_caption/java/Solution3582_GenerateTagForVideoCaption_Approach1Test.java)
- [`Solution3582_GenerateTagForVideoCaption_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3582_generate_tag_for_video_caption/java/Solution3582_GenerateTagForVideoCaption_Approach2Test.java)
- [`Solution3582_GenerateTagForVideoCaption_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3582_generate_tag_for_video_caption/java/Solution3582_GenerateTagForVideoCaption_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
