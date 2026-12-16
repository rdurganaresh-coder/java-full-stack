<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #451 — Sort Characters By Frequency

### *Heaps & Priority Queues · Hash Table, String, Sorting, Heap (Priority Queue), Bucket Sort, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#451** | 🟡 Medium | Hash Table, String, Sorting, Heap (Priority Queue), Bucket Sort, Counting | [`Solution0451_SortCharactersByFrequency_Approach1.java`](./Solution0451_SortCharactersByFrequency_Approach1.java) · [`Solution0451_SortCharactersByFrequency_Approach2.java`](./Solution0451_SortCharactersByFrequency_Approach2.java) | [Open Problem](https://leetcode.com/problems/sort-characters-by-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, sort it in **decreasing order** based on the **frequency** of the characters. The **frequency** of a character is the number of times it appears in the string.

Return _the sorted string_. If there are multiple answers, return _any of them_.

**Example 1:**
    
    
    **Input:** s = "tree"
    **Output:** "eert"
    **Explanation:** 'e' appears twice while 'r' and 't' both appear once.
    So 'e' must appear before both 'r' and 't'. Therefore "eetr" is also a valid answer.
    

**Example 2:**
    
    
    **Input:** s = "cccaaa"
    **Output:** "aaaccc"
    **Explanation:** Both 'c' and 'a' appear three times, so both "cccaaa" and "aaaccc" are valid answers.
    Note that "cacaca" is incorrect, as the same characters must be together.
    

**Example 3:**
    
    
    **Input:** s = "Aabb"
    **Output:** "bbAa"
    **Explanation:** "bbaA" is also a valid answer, but "Aabb" is incorrect.
    Note that 'A' and 'a' are treated as two different characters.
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^5`
  * `s` consists of uppercase and lowercase English letters and digits.

---

## ☕ Java Solutions

### 💡 Approach 1: ❌ You don't understand? You'll understand NOW! ✅ — [`Solution0451_SortCharactersByFrequency_Approach1.java`](./Solution0451_SortCharactersByFrequency_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**Basic concept**

We have a **string `s`**, and we need to sort its characters **in descending order of frequency**. That is, the characters that occur most often should go first, then those that are less common, and so on.

**Example:** For the string "tree", the result can be "eert" or "eetr", because 'e' occurs 2 times, and 't' and 'r' occur 1 time each.

**Step-by-step algorithm**

**Step 1: Counting the frequency of characters**

**What's going on here:**
- We are creating a `HashMap` to store pairs of "symbol → number of its occurrences"
- We go through **each character** of the original string
- We update the counter for each character: if the character is already in the map, we increase the counter by 1, if not, we add it with an initial value of 1

**The `getOrDefault()`** method is our lifeline:
- `freq.get(c)` tries to get the current value for the character `c`
- If the character is not in the map, returns `0' (default value)
- Then we add 1 and save it back to the map

**Example for the string "tree":**

**Step 2: Create a Priority Queue (Max Heap)**

**What is a `PriorityQueue`?**
- This is a special queue where items are stored in a certain order.
- By default, this is the Min Heap (the smallest element first)
- But we need the Max Heap (the largest element first)

**Lambda expression `(a, b) -> b.getValue() - a.getValue()`**:
- This is our **comparator** - element comparison rule
- `a.getValue()` and `b.getValue()` are character frequencies
- If `b.getValue() - a.getValue()` > 0, then `b` has a higher priority than `a`
- Thus, characters with **higher frequency** will have **higher priority**

**Analogy:* Imagine that you are standing in line at the canteen. They are usually served in order (FIFO). But here, those with more "hunger points" (character frequency) go ahead!

**What is `Map.Entry'?**

**Basic definition**

`Map.Entry` is **an "internal interface"** inside the `Map` interface, which is **A SINGLE key-value pair** in the map.

**A simple analogy:**
- `Map' is the entire dictionary
- `Map.Entry' is ONE page in the dictionary (a word + its definition)

**Map.Entry structure**

Each `Map.Entry` contains:
- **`K getKey()`** - returns the key
- **`V getValue()`** - returns the value
- **`V setValue(V value)`** - sets a new value

**How do we get the Map.Entry?**

**The `entrySet()` method**

**What does `entrySet()` return?**
- Returns `Set<Map.Entry<K, V>>` - the set of all key-value pairs
- For our example: `[('a', 3), ('b', 1)]`

**Visualization for the map `{'a': 3, 'b':1, 'c': 2}`**

**The `entrySet()` method returns a COLLECTION of these Map.Entry objects.**

**Why do we need Map.Entry in our code?**

**Problem without Map.Entry**

Without `Map.Entry` we would have to do this:

**Problems:**
1. **Multiple access to the map** - `freq.get(b)` and `freq.get(a)` are called at EACH comparison
2. **Less efficient** - hash search in the map every time
3. **More complex code**

**Solution with Map.Entry**

**Advantages:**
1. **Values are immediately available** - no need to do an additional search in the map
2. **More efficient** - comparison is instant
3. **Cleaner code** - all information in one object

**Step 3: Filling the queue**

**What is `entrySet()`?**
- These are all key-value pairs from our map
- For "tree" it will be: [('t',1), ('r',1), ('e',2)]

**What happens in the queue:**
The queue automatically rearranges the items according to our comparator:

**Step 4: Building the Result**

**StringBuilder** is our "string builder":
- More efficient than string concatenation using `+`
- Because during normal concatenation, new String objects are created

**The while loop:**
- `pq.poll()` - extracts and deletes the item with the **highest priority** from the queue
- In the first iteration, this will be the symbol with the highest frequency.

**The `repeat()` method** is real magic:
- `String.valueOf(entry.getKey())` - converts a character to a string
- `.repeat(entry.getValue())` - repeats this string as many times as the frequency of the character

**Example for "tree":**
``
Iteration 1: entry = ('e', 2) → result = "ee"
Iteration 2: entry = ('t', 1) → result = "eet"
Iteration 3: entry = ('r', 1) → result = "eetr"
``

**Visualization for the string "aabbcccc"**

**Step 1: Counting Frequencies**

**Step 2: Priority Queue**

**Step 3: Building the result**

**Result: "cccaabb"**

**Key ideas**

1. **HashMap for counting** is an ideal tool for frequency analysis
2. **Max Heap via PriorityQueue** - automatic sorting in descending order of frequency
3. **String.repeat()** is an elegant solution for repeating characters
4. **StringBuilder** - efficient construction of large strings

**A physical analogy**

Imagine that you are a concert organizer:
- **HashMap** is your database of artists and the number of their fans
- **PriorityQueue** is the schedule of performances: who is more popular - performs first
- **StringBuilder** is a stage where artists perform sequentially
- **repeat()** - A popular artist performs several songs in a row!

---

---
**💡 *Want to go deeper?**

**In my LinkedIn, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code) |**

_Explanation source: [original post](https://leetcode.com/problems/sort-characters-by-frequency/solutions/7267450/)_

```java
import java.util.*;

public class Solution0451_SortCharactersByFrequency_Approach1 {
    Map<Character, Integer> freq = new HashMap<>();
    
    for (char c : s.toCharArray()) {
        freq.put(c, freq.getOrDefault(c, 0) + 1);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0451_SortCharactersByFrequency_Approach2.java`](./Solution0451_SortCharactersByFrequency_Approach2.java)

```java
import java.util.*;

public class Solution0451_SortCharactersByFrequency_Approach2 {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        PriorityQueue<pair> q = new PriorityQueue<>((a, b) -> b.f - a.f);
        for(char c: map.keySet())
            q.add(new pair(c, map.get(c)));
        
        StringBuilder res = new StringBuilder();
        while(!q.isEmpty()){
            pair r = q.poll();
            int f = r.f;
            while(f > 0){
                res.append(r.c);
                f--;
            }
        }   
        return res.toString();    
    }
}
class pair{
    char c;
    int f;
    
    public pair(char c, int f){
        this.c = c;
        this.f = f;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0451_SortCharactersByFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0451_sort_characters_by_frequency/java/Solution0451_SortCharactersByFrequency_Approach1Test.java)
- [`Solution0451_SortCharactersByFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0451_sort_characters_by_frequency/java/Solution0451_SortCharactersByFrequency_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
