<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1156 — Swap For Longest Repeated Character Substring

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1156** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.java) · [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.java) · [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `text`. You can swap two of the characters in the `text`.

Return _the length of the longest substring with repeated characters_.

**Example 1:**
    
    
    **Input:** text = "ababa"
    **Output:** 3
    **Explanation:** We can swap the first 'b' with the last 'a', or the last 'b' with the first 'a'. Then, the longest repeated character substring is "aaa" with length 3.
    

**Example 2:**
    
    
    **Input:** text = "aaabaaa"
    **Output:** 6
    **Explanation:** Swap 'b' with the last 'a' (or the first 'a'), and we get longest repeated character substring "aaaaaa" with length 6.
    

**Example 3:**
    
    
    **Input:** text = "aaaaa"
    **Output:** 5
    **Explanation:** No need to swap, longest repeated character substring is "aaaaa" with length is 5.
    

**Constraints:**

  * `1 <= text.length <= 2 * 10^4`
  * `text` consist of lowercase English characters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Java|| Optimised — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(26)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/solutions/6367436/)_

```java
import java.util.*;

public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1 {
    public int maxRepOpt1(String text) {
        int arr [] = new int [26];
        for(int a=0;a<text.length();a++){
            arr[text.charAt(a)-'a']++;
        }
        int i=0;
        int len=0;
        int n = text.length();
        while(i<n){
            int j=i;
            while(j<n&&text.charAt(j)==text.charAt(i)){
                ++j;
            }
            int block1 = j-i;
            int k = j+1;
            while(k<n&&text.charAt(k)==text.charAt(i)){
                ++k;
            }
            int block2 = k-j-1;
            len = Math.max(len,Math.min(block1+block2+1,arr[text.charAt(i)-'a']));
            i=j;
        }
        return len;
    }
}
```

### 💡 Approach 2: Simple prefix suffix solution - beginner friendly — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/solutions/8453348/)_

```java
import java.util.*;

public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2 {
    public int maxRepOpt1(String text) {
        int[] prefix = new int[text.length()];
        int[] suffix = new int[text.length()];
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:text.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        prefix[0] = 1;
        int res = 1;
        suffix[text.length()-1] = 1;
        for(int i=1;i<text.length();i++){
            if(text.charAt(i)==text.charAt(i-1)){
                prefix[i] = prefix[i-1]+1;
            }else{
                prefix[i] = 1;
            }
        }
        for(int i=text.length()-2;i>=0;i--){
            if(text.charAt(i)==text.charAt(i+1)){
                suffix[i] = suffix[i+1]+1;
            }else{
                suffix[i] = 1;
            }
        }
        for(int i=1;i<text.length()-1;i++){
            int rem = 0;
            int cnt = 0;
            if(text.charAt(i-1)==text.charAt(i+1)){
                if(text.charAt(i)==text.charAt(i-1)){
                    cnt = prefix[i-1]+suffix[i+1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    res = Math.max(res,prefix[i-1]+suffix[i+1]+1);
                    continue;
                }else{
                    cnt = prefix[i-1]+suffix[i+1];
                    rem = map.get(text.charAt(i-1))-cnt;
                }
                if(rem>0){
                    res = Math.max(res,prefix[i-1]+suffix[i+1]+1);
                }else{
                    res = Math.max(res,prefix[i-1]+suffix[i+1]);
                }
            }else{
                if(text.charAt(i)==text.charAt(i+1)){
                    cnt = suffix[i+1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    if(rem>0){
                        res = Math.max(res,suffix[i+1]+2);
                    }else{
                        res = Math.max(res,suffix[i+1]+1);
                    }
                }else if(text.charAt(i)==text.charAt(i-1)){
                    cnt = prefix[i-1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    if(rem>0){
                        res = Math.max(res,prefix[i-1]+2);
                    }else{
                        res = Math.max(res,prefix[i+1]+1);
                    }
                }else{
                    rem = -1;
                }
                
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: MOST INTITUTIVE APPROACH !!!!! — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.java`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.java)

```java
import java.util.*;

public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3 {
    public int maxRepOpt1(String text) {
        int n = text.length();
        int[] totalCount = new int[26]; // har char ka total count

        for (char ch : text.toCharArray()) {
            totalCount[ch - 'a']++;
        }

        int ans = 0;

        // har character ke liye window check karenge
        for (char target = 'a'; target <= 'z'; target++) {
            if (totalCount[target - 'a'] == 0) continue; // agar wo char hai hi nahi

            int start = 0, countTarget = 0, extra = 0;

            for (int end = 0; end < n; end++) {
                if (text.charAt(end) == target) {
                    countTarget++;
                } else {
                    extra++;
                }

                // window me 1 se jyada "different char" nahi hona chahiye
                while (extra > 1) {
                    if (text.charAt(start) != target) extra--;
                    else countTarget--;
                    start++;
                }

                // current window ka length calculate karo
                int windowLen = end - start + 1;
                // agar is char ka total aur zyada hai, ek extra swap kar sakte ho
                ans = Math.max(ans, Math.min(windowLen, totalCount[target - 'a']));
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/java/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1Test.java)
- [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/java/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2Test.java)
- [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/java/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
