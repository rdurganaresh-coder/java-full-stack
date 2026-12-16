<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #535 — Encode and Decode TinyURL

### *Design & Data Structures · Hash Table, String, Design, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#535** | 🟡 Medium | Hash Table, String, Design, Hash Function | [`Solution0535_EncodeAndDecodeTinyurl_Approach1.java`](./Solution0535_EncodeAndDecodeTinyurl_Approach1.java) · [`Solution0535_EncodeAndDecodeTinyurl_Approach2.java`](./Solution0535_EncodeAndDecodeTinyurl_Approach2.java) | [Open Problem](https://leetcode.com/problems/encode-and-decode-tinyurl/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> Note: This is a companion problem to the [System Design](https://leetcode.com/discuss/interview-question/system-design/) problem: [Design TinyURL](https://leetcode.com/discuss/interview-question/124658/Design-a-URL-Shortener-\(-TinyURL-\)-System/).

TinyURL is a URL shortening service where you enter a URL such as `https://leetcode.com/problems/design-tinyurl` and it returns a short URL such as `http://tinyurl.com/4e9iAk`. Design a class to encode a URL and decode a tiny URL.

There is no restriction on how your encode/decode algorithm should work. You just need to ensure that a URL can be encoded to a tiny URL and the tiny URL can be decoded to the original URL.

Implement the `Solution` class:

  * `Solution()` Initializes the object of the system.
  * `String encode(String longUrl)` Returns a tiny URL for the given `longUrl`.
  * `String decode(String shortUrl)` Returns the original long URL for the given `shortUrl`. It is guaranteed that the given `shortUrl` was encoded by the same object.



**Example 1:**
    
    
    **Input:** url = "https://leetcode.com/problems/design-tinyurl"
    **Output:** "https://leetcode.com/problems/design-tinyurl"
    
    **Explanation:**
    Solution obj = new Solution();
    string tiny = obj.encode(url); // returns the encoded tiny url.
    string ans = obj.decode(tiny); // returns the original url after decoding it.
    

**Constraints:**

  * `1 <= url.length <= 10^4`
  * `url` is guaranteed to be a valid URL.

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0535_EncodeAndDecodeTinyurl_Approach1.java`](./Solution0535_EncodeAndDecodeTinyurl_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We're building a URL shortening service - kind of like when you take a super long web address and turn it into something like "tiny.url/abc123". The challenge is simple: we need to take any URL (which can be thousands of characters long) and produce a much shorter version that we can later expand back to the original.

**Key Insight:** This isn't about complex cryptography - it's just about creating a mapping. Every long URL gets a unique short code, and we store both directions so we can translate back and forth whenever needed.

---

**EXAMPLES OF WORK**

**💠 **Example 1: First-time encoding**

**What happens:**
- This URL isn't in our system yet
- Counter increments from 1000 to 1001
- 1001 in base62 is "qB" (using our encoding scheme)
- We store: "qB" → "httрs://example.com/very/long/path/to/page.html"
- **Result:** "httр://tiny.url/qB"

**💠 **Example 2: Encoding the same URL again**

**What happens:**
- We check our long_to_short map and find it's already there with code "qB"
- **Result:** "httр://tiny.url/qB" (same as before - consistency!)

**💠 **Example 3: Decoding a short URL**

**What happens:**
- Extract the code "qB" from the URL
- Look up "qB" in our short_to_long map
- **Result:** "httрs://example.com/very/long/path/to/page.html"

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP OUR DATA STRUCTURES</span>**

**What's happening here:**
- **short_to_long** → A map that takes a short code (like "qB") and gives us back the original long URL. This is for decoding.
- **long_to_short** → A map that takes a long URL and gives us its short code. This is for checking if we've already shortened a URL before.
- **counter** → An atomic counter that starts at 1000. It's atomic so multiple threads can safely increment it without collisions. We start at 1000 to ensure our first codes are at least 2 characters in base62.
- **BASE62** → All 62 characters we can use in our short codes. Base62 is great because it's URL-safe and gives us 62ⁿ possible codes with n characters.
- **DOMAIN** → The fixed prefix for all our short URLs. Every shortened URL will start with "httр://tiny.url/"

**Simply put:** We're setting up our "phone book" - two directories that let us look up URLs in both directions, plus the tools to generate new unique IDs.

---

**<span style="color:#1E90FF">STEP 2: ENCODING A LONG URL</span>**

**Step-by-step breakdown:**

1. **Check if we've seen this URL before:**

   → First, we check our long_to_short map. If this URL already has a short code, we return it immediately. This ensures consistency - the same long URL always gets the same short URL.

2. **Generate a new short code:**

   → If it's a new URL, we increment our atomic counter and convert the number to base62. The incrementAndGet() method does two things atomically: increments the counter and returns the new value.

3. **Store the mapping in both directions:**

   → We store the new mapping in both hash maps. Now we can look up in either direction.

4. **Return the full short URL:**

   → We combine our domain prefix with the short code to get the complete shortened URL.

**What NOT to do here:** Don't try to hash the URL directly or use random strings. While that might work, using a simple counter with base62 encoding gives us predictable, sequential codes that are easy to manage and guaranteed to be unique.

---

**<span style="color:#1E90FF">STEP 3: DECODING A SHORT URL</span>**

**Step-by-step breakdown:**

1. **Extract the short code:**

   → We remove the "httр://tiny.url/" prefix from the short URL to get just the code part. For "httр://tiny.url/qB", this gives us "qB".

2. **Look up the original URL:**

   → We look up the code in our short_to_long map. If we find it, we return the original long URL. If not (which shouldn't happen with valid input), we return an empty string.

**The beauty of this:** Decoding is incredibly fast - just a hash map lookup. No complex calculations, no database queries. It's O(1) time complexity, which means it takes roughly the same amount of time regardless of how many URLs we've shortened.

---

**<span style="color:#1E90FF">STEP 4: BASE62 ENCODING</span>**

**How base62 encoding works:**

1. **Initialize a string builder:**

   → We'll build our base62 string character by character.

2. **Convert to base62 digit by digit:**

   → This is the standard base conversion algorithm:
   - Take the number modulo 62 to get the remainder (0-61)
   - Use that remainder as an index into our BASE62 string to get the corresponding character
   - Divide the number by 62 to move to the next digit
   - Repeat until the number becomes 0

3. **Reverse and return:**

   → Because we get the least significant digit first, we need to reverse the string to get the correct base62 representation.

**Example for num = 1001:**

**Important note about the do-while:** We use `do-while` instead of `while` to handle the case when num = 0. With our counter starting at 1000, this isn't needed, but it's good practice.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/encode-and-decode-tinyurl/solutions/7394042/)_

```java
import java.util.*;

public class Solution0535_EncodeAndDecodeTinyurl_Approach1 {
    private HashMap<String, String> short_to_long = new HashMap<>();
    private HashMap<String, String> long_to_short = new HashMap<>();
    private AtomicLong counter = new AtomicLong(1000);
    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String DOMAIN = "http://tiny.url/";
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0535_EncodeAndDecodeTinyurl_Approach2.java`](./Solution0535_EncodeAndDecodeTinyurl_Approach2.java)

```java
import java.util.*;

public class Solution0535_EncodeAndDecodeTinyurl_Approach2 {
    public class Codec {
        Map<String, String> map = new HashMap<>();
    
        // Encodes a URL to a shortened URL.
        public String encode(String longUrl) {
            String key = "gjhgjhg7666";
            map.put(key, longUrl);
            return key;
        }
    
        // Decodes a shortened URL to its original URL.
        public String decode(String shortUrl) {
            return map.get(shortUrl);
    
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0535_EncodeAndDecodeTinyurl_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_0535_encode_and_decode_tinyurl/java/Solution0535_EncodeAndDecodeTinyurl_Approach1Test.java)
- [`Solution0535_EncodeAndDecodeTinyurl_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_0535_encode_and_decode_tinyurl/java/Solution0535_EncodeAndDecodeTinyurl_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
