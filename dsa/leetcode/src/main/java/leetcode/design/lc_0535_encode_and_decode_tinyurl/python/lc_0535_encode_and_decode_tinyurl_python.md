[← Back to Design & Data Structures](../../README.md)

# 🧩 #535 — Encode and Decode TinyURL (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0535_EncodeAndDecodeTinyurl_test.py`](../../../../../../test/python/design/lc_0535_encode_and_decode_tinyurl/Solution0535_EncodeAndDecodeTinyurl_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0535_EncodeAndDecodeTinyurl.py`](./Solution0535_EncodeAndDecodeTinyurl.py)

```python
class Codec:
    def __init__(self):
        self.encodeMap = {}
        self.decodeMap = {}
        self.base = "http://tinyurl.com/"

    def encode(self, longUrl: str) -> str:
        """Encodes a URL to a shortened URL.
        """
        if longUrl not in self.encodeMap: 
            shortUrl = self.base + str(len(self.encodeMap) + 1)
            self.encodeMap[longUrl] = shortUrl
            self.decodeMap[shortUrl] = longUrl
        return self.encodeMap[longUrl]

    def decode(self, shortUrl: str) -> str:
        """Decodes a shortened URL to its original URL.
        """
        return self.decodeMap[shortUrl]
```
