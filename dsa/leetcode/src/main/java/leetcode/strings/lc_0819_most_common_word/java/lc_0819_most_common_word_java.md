<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #819 — Most Common Word

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#819** | 🟢 Easy | Array, Hash Table, String, Counting | [`Solution0819_MostCommonWord_Approach1.java`](./Solution0819_MostCommonWord_Approach1.java) · [`Solution0819_MostCommonWord_Approach2.java`](./Solution0819_MostCommonWord_Approach2.java) · [`Solution0819_MostCommonWord_Approach3.java`](./Solution0819_MostCommonWord_Approach3.java) | [Open Problem](https://leetcode.com/problems/most-common-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `paragraph` and a string array of the banned words `banned`, return _the most frequent word that is not banned_. It is **guaranteed** there is **at least one word** that is not banned, and that the answer is **unique**.

The words in `paragraph` are **case-insensitive** and the answer should be returned in **lowercase**.

**Note** that words can not contain punctuation symbols.

**Example 1:**
    
    
    **Input:** paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.", banned = ["hit"]
    **Output:** "ball"
    **Explanation:** 
    "hit" occurs 3 times, but it is a banned word.
    "ball" occurs twice (and no other word does), so it is the most frequent non-banned word in the paragraph. 
    Note that words in the paragraph are not case sensitive,
    that punctuation is ignored (even if adjacent to words, such as "ball,"), 
    and that "hit" isn't the answer even though it occurs more because it is banned.
    

**Example 2:**
    
    
    **Input:** paragraph = "a.", banned = []
    **Output:** "a"
    

**Constraints:**

  * `1 <= paragraph.length <= 1000`
  * paragraph consists of English letters, space `' '`, or one of the symbols: `"!?',;."`.
  * `0 <= banned.length <= 100`
  * `1 <= banned[i].length <= 10`
  * `banned[i]` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0819_MostCommonWord_Approach1.java`](./Solution0819_MostCommonWord_Approach1.java)

```java
import java.util.*;

public class Solution0819_MostCommonWord_Approach1 {
    public String mostCommonWord(String paragraph, String[] banned) {

        // 1). replace the punctuations with spaces,
        // and put all letters in lower case
        String normalizedStr = paragraph.replaceAll("[^a-zA-Z0-9 ]", " ").toLowerCase();

        // 2). split the string into words
        String[] words = normalizedStr.split("\\s+");

        Set<String> bannedWords = new HashSet();
        for (String word : banned)
            bannedWords.add(word);

        Map<String, Integer> wordCount = new HashMap();
        // 3). count the appearance of each word, excluding the banned words
        for (String word : words) {
            if (!bannedWords.contains(word))
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // 4). return the word with the highest frequency
        return Collections.max(wordCount.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0819_MostCommonWord_Approach2.java`](./Solution0819_MostCommonWord_Approach2.java)

```java
import java.util.*;

public class Solution0819_MostCommonWord_Approach2 {
    public String mostCommonWord(String paragraph, String[] banned) {

        Set<String> bannedWords = new HashSet();
        for (String word : banned)
            bannedWords.add(word);

        String ans = "";
        int maxCount = 0;
        Map<String, Integer> wordCount = new HashMap();
        StringBuilder wordBuffer = new StringBuilder();
        char[] chars = paragraph.toCharArray();

        for (int p = 0; p < chars.length; ++p) {
            char currChar = chars[p];

            // 1). consume the characters in a word
            if (Character.isLetter(currChar)) {
                wordBuffer.append(Character.toLowerCase(currChar));
                if (p != chars.length - 1)
                    // skip the rest of the processing
                    continue;
            }

            // 2). at the end of one word or at the end of paragraph
            if (wordBuffer.length() > 0) {
                String word = wordBuffer.toString();
                // identify the maximum count while updating the wordCount table.
                if (!bannedWords.contains(word)) {
                    int newCount = wordCount.getOrDefault(word, 0) + 1;
                    wordCount.put(word, newCount);
                    if (newCount > maxCount) {
                        ans = word;
                        maxCount = newCount;
                    }
                }
                // reset the buffer for the next word
                wordBuffer = new StringBuilder();
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 💰 The LAST Explanation You'll Ever Need! | Briefly/Detailed Explanation 💰 — [`Solution0819_MostCommonWord_Approach3.java`](./Solution0819_MostCommonWord_Approach3.java)

#### 📝 Explanation

**Most Common Word - Ultimate Explanation**

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**🎯 **TL;DR - The Core Idea**

**Problem:** Find the most frequent word in a paragraph that isn't banned.

**Key Insight:** Clean the string → Split into words → Count frequencies → Exclude banned words → Find max frequency.

**Smart Approach:** Use HashSet for banned words for O(1) lookup, HashMap for frequency counting.

**Why It Works:** Efficient lookup and counting with proper string preprocessing.

**Space:** O(n) - For storing words and frequencies
**Time:** O(n) - Single pass through paragraph

---

**🧠 **Complete Code with Line-by-Line Explanation**

---

**🔍 **Deep Dive into Key Lines**

**Line 2: The Critical Regex Split**

**What's happening:** We're splitting the string on sequences of non-alphabetic characters!
**Why it works:** `[^a-z]+` means "one or more characters that are NOT lowercase letters a-z"

**Regex breakdown:**
- `[^a-z]` - Match any character NOT in range a-z
- `+` - Match one or more of these characters
- This handles punctuation like `!?.,;'"` and spaces

**Example:** `"Hello, world! Test."` → `["hello", "world", "test"]`

**Lines 7-11: Banned Word Check**

**Why linear search:** Simple and works for small banned lists!
**Optimization tip:** For larger banned lists, use HashSet for O(1) lookup!

**Line 13: Frequency Counting**

**The magic method:** `getOrDefault(key, defaultValue)`
- If word exists: returns current count
- If word doesn't exist: returns 0 (default)
- Then we add 1 and store back

**Alternative approach:**

**<span style="color:red">------- DETAILED EXPLANATION --------</span>**

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #74b9ff, #0984e3); padding: 12px; border-radius: 8px; border-left: 5px solid #0984e3;">
<strong>🎯 PROGRESS: Initial Setup (0%)</strong>
</summary>

**THE FUNDAMENTALS OF TEXT PROCESSING**

**CORE PROBLEM VISUALIZATION**

Imagine this input:
- Paragraph: `"Bob hit a ball, the hit BALL flew far after it was hit."`
- Banned: `["hit"]`

**Expected processing:**
1. Convert to lowercase: `"bob hit a ball, the hit ball flew far after it was hit."`
2. Split into words: `["bob", "hit", "a", "ball", "the", "hit", "ball", "flew", "far", "after", "it", "was", "hit"]`
3. Remove banned words: `["bob", "a", "ball", "the", "ball", "flew", "far", "after", "it", "was"]`
4. Count frequencies: `ball=2`, all others=1
5. Return: `"ball"`

**The Fundamental Text Processing Principle:** Clean data → Extract features → Apply filters → Find maximum!

**Key Insight:** Text processing often requires multiple normalization steps before analysis can begin.

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Clean, Split, Count, Filter, Find"</span></strong>
</summary>

**MEMORY AID:** Remember this simple phrase: **"Clean, Split, Count, Filter, Find"**

**BREAKDOWN:**
- **CLEAN** - Convert to lowercase, handle punctuation
- **SPLIT** - Break into individual words
- **COUNT** - Track frequency of each word
- **FILTER** - Remove banned words
- **FIND** - Identify the maximum frequency word

**WHY IT WORKS:** This captures the complete pipeline for text frequency analysis problems!
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #a29bfe, #6c5ce7); padding: 12px; border-radius: 8px; border-left: 5px solid #6c5ce7;">
<strong>🎯 PROGRESS: String Normalization (10%)</strong>
</summary>

**STEP 1 - CASE NORMALIZATION**

**WHAT'S HAPPENING HERE:** We're ensuring all characters are lowercase for case-insensitive comparison!

**WHY CASE INSENSITIVITY MATTERS:**
- `"Hello"`, `"hello"`, `"HELLO"` should all be treated as the same word
- Without this, we'd count them as different words
- Essential for accurate frequency counting

**VISUALIZING THE TRANSFORMATION:**

**ALTERNATIVES CONSIDERED:**
- `toUpperCase()` - Also works, but lowercase is more conventional
- Case-sensitive comparison - Would give incorrect results
- Custom normalization - Overly complex for this problem

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why not use case-sensitive comparison?</span></strong>
</summary>

**ANSWER:** Case sensitivity would treat the same word with different cases as different words!

**CONCRETE EXAMPLE:**

**REAL-WORLD ANALOGY:** In a word frequency analysis of a book, we don't care if a word appears at the start of a sentence (capitalized) or in the middle (lowercase) - it's the same word!

**PERFORMANCE NOTE:** `toLowerCase()` is O(n) where n is string length, which is optimal for this operation.
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #55efc4, #00b894); padding: 12px; border-radius: 8px; border-left: 5px solid #00b894;">
<strong>🎯 PROGRESS: Word Extraction (20%)</strong>
</summary>

**STEP 2 - TOKENIZATION WITH REGEX**

**WHAT'S HAPPENING HERE:** We're splitting the string into words using a sophisticated regular expression!

**REGEX DEEP DIVE:**
- `[^a-z]` - Character class matching anything NOT in a-z
- `+` - Quantifier meaning "one or more"
- `[^a-z]+` - Match one or more consecutive non-alphabet characters

**HOW SPLIT WORKS:**
- Finds sequences that match the regex pattern
- Uses those as delimiters
- Returns the text between delimiters as array elements

**CONCRETE EXAMPLE:**

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why use regex instead of simple space splitting?</span></strong>
</summary>

**ANSWER:** Simple space splitting fails with punctuation and multiple separators!

**COMPARISON OF APPROACHES:**

**Simple space split (WRONG):**

**Regex split (CORRECT):**

**OTHER ALTERNATIVES:**
- `split("\\W+")` - \W means non-word characters (similar result)
- Manual parsing with Character.isLetter() - More control but more code
- StringTokenizer - Older approach, not recommended

**EDGE CASES HANDLED:**
- Multiple punctuation: `"hello!!world"` → `["hello", "world"]`
- Mixed separators: `"hello, world;test"` → `["hello", "world", "test"]`
- Leading/trailing punctuation: `".hello"` → `["", "hello"]` (empty string handled later)

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Split on Non-Letters"</span></strong>
</summary>

**MEMORY AID:** **"Split on Non-Letters"**

**REGEX THINKING:**
- **SPLIT** - Use split() method
- **ON** - Using as delimiter
- **NON-LETTERS** - Anything that's not a letter: `[^a-z]`

**WHY IT MATTERS:** This ensures we get clean words without punctuation, which is essential for accurate frequency counting. Words with attached punctuation would be counted separately from their clean versions!
</details>
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #fd79a8, #e84393); padding: 12px; border-radius: 8px; border-left: 5px solid #e84393;">
<strong>🎯 PROGRESS: Data Structure Setup (30%)</strong>
</summary>

**STEP 3 - INITIALIZATION**

**WHAT'S HAPPENING HERE:** We're setting up our data structures for the counting process!

**DATA STRUCTURE SELECTION RATIONALE:**

**HashMap for Frequency Counting:**
- **Fast lookup:** O(1) average case for get/put operations
- **Perfect for counting:** Word → Frequency mapping
- **Dynamic sizing:** Handles any number of unique words

**Why not other structures:**
- **Array:** Would need to know all possible words in advance
- **TreeMap:** O(log n) operations, unnecessary sorting
- **LinkedHashMap:** Maintains insertion order, not needed here

**Result Variable:**
- `res` will track our current winning word
- Initialized as empty string (will be replaced)
- Could also initialize as `null` but empty string is safer

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why HashMap instead of other map implementations?</span></strong>
</summary>

**ANSWER:** HashMap provides the best average-case performance for this use case!

**PERFORMANCE COMPARISON:**

| Map Type | Get/Put Time | Space | Best For |
|----------|--------------|-------|----------|
| HashMap | O(1) avg | Medium | General purpose, fast access |
| TreeMap | O(log n) | Medium | Sorted iteration needed |
| LinkedHashMap | O(1) avg | High | Insertion order matters |

**MEMORY CONSIDERATIONS:**
- HashMap uses array + linked lists/red-black trees
- Load factor 0.75 balances time vs space
- Automatic resizing handles any input size

**ALTERNATIVE THINKING:**
If we needed the result in alphabetical order for ties, TreeMap would be better. But problem specifies "return any one" for ties.

**REAL-WORLD SCALING:** For very large texts, HashMap can handle millions of unique words efficiently!
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #fdcb6e, #f39c12); padding: 12px; border-radius: 8px; border-left: 5px solid #f39c12;">
<strong>🎯 PROGRESS: Word Processing Loop (40%)</strong>
</summary>

**STEP 4 - PROCESSING EACH WORD**

**WHAT'S HAPPENING HERE:** We're iterating through all extracted words and filtering out empty strings!

**WHY EMPTY STRING CHECK IS CRITICAL:**
- Regex split can produce empty strings
- Example: `".hello"` → `["", "hello"]`
- Empty strings would waste processing and could cause issues

**ENHANCED FOR-LOOP BENEFITS:**
- Clean, readable syntax
- Avoids index management
- Works with any Iterable (arrays, collections)

**ALTERNATIVE APPROACHES:**

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why check for empty strings after split?</span></strong>
</summary>

**ANSWER:** The regex split can produce empty strings in edge cases, and we need to handle them!

**COMMON SCENARIOS FOR EMPTY STRINGS:**

**Leading punctuation:**

**Trailing punctuation:**

**Multiple consecutive punctuation:**

**WHY SKIP EMPTY STRINGS:**
- They're not real words
- Counting them would be incorrect
- They waste memory and processing time
- Could affect max frequency calculation

**PERFORMANCE IMPACT:** Skipping empty strings is O(1) per check and prevents unnecessary HashMap operations, making the algorithm more efficient!

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Skip the Blanks"</span></strong>
</summary>

**MEMORY AID:** **"Skip the Blanks"**

**MEANING:**
- **SKIP** - Use continue statement
- **THE BLANKS** - Empty strings from splitting

**WHY IT MATTERS:** This simple check prevents incorrect counting and improves efficiency. Empty strings are artifacts of the splitting process, not real data we want to analyze!
</details>
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #81ecec, #00cec9); padding: 12px; border-radius: 8px; border-left: 5px solid #00cec9;">
<strong>🎯 PROGRESS: Banned Word Filtering (50%)</strong>
</summary>

**STEP 5 - BANNED WORD CHECK**

**WHAT'S HAPPENING HERE:** We're checking if the current word appears in the banned list using linear search!

**LINEAR SEARCH CHARACTERISTICS:**
- **Time Complexity:** O(m) where m = banned list size
- **Simple to implement:** Easy to understand and debug
- **Early termination:** Break when match found

**WHY THIS APPROACH WORKS WELL:**
- Banned lists are typically small in programming problems
- Simple and straightforward
- No additional data structure overhead

**OPTIMIZATION FOR LARGER BANNED LISTS:**

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: When should we use HashSet instead of linear search?</span></strong>
</summary>

**ANSWER:** Use HashSet when the banned list is large (> 10-20 elements) or when performance is critical!

**PERFORMANCE ANALYSIS:**

**Linear Search (current approach):**
- Best case: O(1) - banned word at start of list
- Worst case: O(m) - word not banned or at end
- Average case: O(m/2)

**HashSet Approach:**
- Best/Worst/Average case: O(1) - constant time lookup
- Setup cost: O(m) to build the set

**BREAKPOINT CALCULATION:**
- For small m (< 10): Linear search may be faster due to no setup cost
- For large m (> 20): HashSet is significantly faster
- For very large m: HashSet is essential

**MEMORY CONSIDERATIONS:**
- Linear search: No extra memory
- HashSet: O(m) additional memory

**PROBLEM CONTEXT:** In LeetCode-style problems, banned lists are typically small, so linear search is acceptable and simpler!

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Small List? Linear Fast!"</span></strong>
</summary>

**MEMORY AID:** **"Small List? Linear Fast!"**

**DECISION TREE:**
- **SMALL LIST** - If banned list has few elements (< 10-20)
- **LINEAR** - Use simple linear search
- **FAST** - It's efficient for small datasets

**FOR LARGER LISTS:** **"Big List? Hash Quick!"** - Use HashSet for O(1) lookups!

This helps choose the right approach based on input size characteristics!
</details>
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #fab1a0, #e17055); padding: 12px; border-radius: 8px; border-left: 5px solid #e17055;">
<strong>🎯 PROGRESS: Frequency Counting (60%)</strong>
</summary>

**STEP 6 - UPDATE FREQUENCY COUNT**

**WHAT'S HAPPENING HERE:** We're updating the frequency count for non-banned words using a clever HashMap method!

**getOrDefault() MAGIC:**
- **If word exists:** returns current count
- **If word doesn't exist:** returns default value (0)
- **Then we add 1** and store back

**HOW FREQUENCY COUNTING EVOLVES:**

**ALTERNATIVE IMPLEMENTATIONS:**

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why is getOrDefault() better than traditional approach?</span></strong>
</summary>

**ANSWER:** `getOrDefault()` is more concise, readable, and avoids multiple map lookups in some cases!

**PERFORMANCE COMPARISON:**

**Traditional approach:**

**getOrDefault() approach:**

**READABILITY COMPARISON:**
- Traditional: 5 lines, more complex logic
- getOrDefault(): 1 line, clear intent

**ERROR-PRONENESS:**
- Traditional: Forgetting the else clause, off-by-one errors
- getOrDefault(): Hard to get wrong

**MODERN JAVA PRACTICE:** `getOrDefault()` is preferred in modern Java code for its simplicity and clarity!

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Get or Default, Then Increment"</span></strong>
</summary>

**MEMORY AID:** **"Get or Default, Then Increment"**

**SEQUENCE:**
1. **GET OR DEFAULT** - `map.getOrDefault(key, defaultValue)`
2. **THEN** - Use the result
3. **INCREMENT** - Add 1 to the count

**WHY IT'S ELEGANT:** This pattern handles both new and existing keys gracefully in a single, readable line of code. It's the idiomatic way to do frequency counting in modern Java!
</details>
</details>
</details>

---

<details>
<summary style="color: #2c3e50; background: linear-gradient(135deg, #ff7675, #d63031); padding: 12px; border-radius: 8px; border-left: 5px solid #d63031;">
<strong>🎯 PROGRESS: Finding Maximum Frequency (70%)</strong>
</summary>

**STEP 7 - FIND MOST FREQUENT WORD**

**WHAT'S HAPPENING HERE:** We're iterating through all word-frequency pairs to find the maximum value!

**THE MAX-FINDING ALGORITHM:**
- Initialize `maxCount = 0` and `res = ""`
- For each entry, compare its value with current max
- If larger, update both maxCount and result word
- Continue until all entries processed

**WHY ENTRY SET ITERATION:**
- More efficient than separate key lookups
- `entrySet()` gives both key and value together
- Avoids calling `map.get(key)` for each key

**ALTERNATIVE APPROACHES:**

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">🤔 QUESTION: Why not use Collections.max() with custom comparator?</span></strong>
</summary>

**ANSWER:** We could, but the manual iteration gives us more control and is equally efficient!

**COMPARISON OF APPROACHES:**

**Manual iteration (current approach):**

**Using Collections.max():**

**PROS AND CONS:**

| Approach | Pros | Cons |
|----------|------|------|
| Manual | Simple, clear logic | More code |
| Collections.max() | Concise | Less obvious for beginners |
| Streams | Functional style | Overkill for simple case |

**PERFORMANCE:** Both are O(n) where n is number of unique words!

**READABILITY:** Manual iteration is often preferred in interviews for its clarity and step-by-step logic!

<details>
<summary style="color: #d63031; background: #ffeaa7; padding: 10px; border-radius: 6px; border-left: 4px solid #e17055;">
<strong><span style="color: #B8860B; font-size: 17px">💡 MNEMONIC: "Track Max, Update Both"</span></strong>
</summary>

**MEMORY AID:** **"Track Max, Update Both"**

**MAX-FINDING PATTERN:**
1. **TRACK MAX** - Keep current maximum count and associated word
2. **UPDATE BOTH** - When finding new max, update both count AND word

**COMMON MISTAKE:** Forgetting to update the result word when updating the max count!

**WHY BOTH MATTER:** We need both the maximum frequency value AND which word achieved that frequency. This pattern ensures they stay synchronized throughout the iteration!
</details>
</details>
</details>

---

**🧠 **MASTER MNEMONIC SUMMARY**

**"Clean, Split, Count, Filter, Find"**

- **Clean** - Convert to lowercase for case insensitivity
- **Split** - Use regex to extract clean words
- **Count** - Use HashMap with getOrDefault for frequencies
- **Filter** - Check against banned list
- **Find** - Iterate to find maximum frequency word

This problem teaches essential text processing skills that are fundamental to natural language processing, data analysis, and many real-world applications!

**<span style="color:#00FFFF"> Algorithm Architecture: Most Common Word</span>**

**🎯 **MAIN FLOW**

**🔧 **KEY COMPONENTS**

**1. Data Structures**

- `String[] words` - Tokenized word array
- `Map<String, Integer> map` - Word frequency counter
- `String res` - Result holder
- `int maxCount` - Maximum frequency tracker

**2. Core Logic Flow**

**3. Word Processing Engine**

**⚡ **PERFORMANCE CHARACTERISTICS**

**Time Complexity: O(n + m × k)**

- **n** - Length of paragraph (for splitting and processing)
- **m** - Number of words after tokenization
- **k** - Size of banned array (for linear search)
- Optimal for typical input sizes

**Space Complexity: O(n)**

- Storage for tokenized words array
- HashMap for frequency counting
- Linear to input size

**Algorithm Classification**

- **Category:** String Processing & Frequency Analysis
- **Pattern:** Map-Reduce approach
- **Optimization:** Efficient text preprocessing

---

**🎨 **VISUAL EXECUTION PATTERN**

---

**🔄 **DETAILED PROCESSING PIPELINE**

**Text Preprocessing Stage**

**Frequency Analysis Stage**

**Decision Points**

---

<table border="1" style="border-collapse: collapse; width: 100%; margin: 20px 0; background: white;">
<tr style="background: #74b9ff; color: white;">
<th>Processing Stage</th>
<th>Operation</th>
<th>Complexity</th>
</tr>
<tr>
<td>Text Normalization</td>
<td>toLowerCase() conversion</td>
<td>O(n)</td>
</tr>
<tr style="background: #f1f2f6">
<td>Tokenization</td>
<td>Regex split on non-letters</td>
<td>O(n)</td>
</tr>
<tr>
<td>Empty Filtering</td>
<td>Skip empty strings</td>
<td>O(m)</td>
</tr>
<tr style="background: #f1f2f6">
<td>Banned Checking</td>
<td>Linear search through banned</td>
<td>O(m × k)</td>
</tr>
<tr>
<td>Frequency Counting</td>
<td>HashMap put operations</td>
<td>O(m)</td>
</tr>
<tr style="background: #f1f2f6">
<td>Max Finding</td>
<td>Iterate through entrySet</td>
<td>O(m)</td>
</tr>
</table>

---

**🎯 **ALGORITHM OPTIMIZATION PATHS**

**Current Approach (Baseline)**

- Linear banned search: Simple, works for small k
- Regex tokenization: Handles punctuation well
- HashMap counting: Efficient frequency tracking

**Optimized Approach (Large Inputs)**

**Performance Tradeoffs**

| Approach | Small k | Large k | Memory |
|----------|---------|---------|--------|
| Linear Search | Fast | Slow | O(1) |
| HashSet | Setup cost | Fast | O(k) |

---

**🔍 **CRITICAL ALGORITHM INSIGHTS**

**Regex Choice Rationale**

- `[^a-z]+` vs `\\W+` - Both work, former more explicit
- Handles multiple punctuation: `"hello!!world"` → `["hello", "world"]`
- Properly splits mixed separators: `"hello, world;test"`

**Empty String Handling**

- Critical edge case from leading/trailing punctuation
- Prevents incorrect counting and wasted operations
- Simple `continue` statement efficiently handles this

**Case Normalization Necessity**

- Ensures "Word", "word", "WORD" are treated identically
- Fundamental for accurate frequency analysis
- Standard practice in text processing pipelines

---

**📊 **MEMORY USAGE BREAKDOWN**

**Primary Storage**

- **Words array**: O(m) where m = number of tokens
- **HashMap**: O(u) where u = unique non-banned words
- **Auxiliary variables**: O(1) constant space

**Typical Memory Profile**

---

**🚀 **SCALABILITY CHARACTERISTICS**

**Horizontal Scaling**

- Algorithm processes text in single pass
- Easily parallelizable for large documents
- Can be adapted for stream processing

**Vertical Scaling**

- HashMap efficiently handles vocabulary growth
- Linear components scale predictably
- Memory usage grows linearly with input

---

---
**💡 *Want to go deeper?**

**In my LinkedIn, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code)**

_Explanation source: [original post](https://leetcode.com/problems/most-common-word/solutions/7275452/)_

```java
import java.util.*;

public class Solution0819_MostCommonWord_Approach3 {
    public String mostCommonWord(String paragraph, String[] banned) {
        // 1. Convert entire paragraph to lowercase for case-insensitive comparison
        //    🔡 Normalize all text to same case!
        String low = paragraph.toLowerCase();
        
        // 2. Split into words using regex that matches non-letter characters
        //    ✂️ Split by anything that's NOT a letter!
        String[] words = low.split("[^a-z]+");
        
        // 3. Initialize result variable
        //    🎯 This will hold our final answer!
        String res = "";

        // 4. Create HashMap to store word frequencies
        //    📊 Track how many times each word appears!
        Map<String, Integer> map = new HashMap<>();
        
        // 5. Process each word from the split array
        //    🔄 Iterate through all extracted words!
        for (String word : words) {
            // 6. Skip empty strings that might result from splitting
            //    🚫 Filter out empty results!
            if (word.isEmpty()) continue; 
            
            // 7. Check if current word is in banned list
            //    ⚠️ Verify word isn't prohibited!
            boolean isBanned = false;
            for (String bannedWord : banned) {
                if (word.equals(bannedWord)) {
                    isBanned = true;
                    break;
                }
            }
            
            // 8. If word is not banned, update its frequency count
            //    ✅ Count only allowed words!
            if (!isBanned) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        
        // 9. Find the word with maximum frequency
        //    🏆 Determine the most common word!
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                res = entry.getKey();
            }
        }

        // 10. Return the most frequent non-banned word
        //     🎉 Mission accomplished!
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0819_MostCommonWord_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0819_most_common_word/java/Solution0819_MostCommonWord_Approach1Test.java)
- [`Solution0819_MostCommonWord_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0819_most_common_word/java/Solution0819_MostCommonWord_Approach2Test.java)
- [`Solution0819_MostCommonWord_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0819_most_common_word/java/Solution0819_MostCommonWord_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
