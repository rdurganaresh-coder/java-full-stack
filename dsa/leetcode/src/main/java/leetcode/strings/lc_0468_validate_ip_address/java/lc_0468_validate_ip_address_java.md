<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #468 — Validate IP Address

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#468** | 🟡 Medium | String | [`Solution0468_ValidateIpAddress_Approach1.java`](./Solution0468_ValidateIpAddress_Approach1.java) · [`Solution0468_ValidateIpAddress_Approach2.java`](./Solution0468_ValidateIpAddress_Approach2.java) · [`Solution0468_ValidateIpAddress_Approach3.java`](./Solution0468_ValidateIpAddress_Approach3.java) | [Open Problem](https://leetcode.com/problems/validate-ip-address/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `queryIP`, return `"IPv4"` if IP is a valid IPv4 address, `"IPv6"` if IP is a valid IPv6 address or `"Neither"` if IP is not a correct IP of any type.

**A valid IPv4** address is an IP in the form `"x_1.x_2.x_3.x_4"` where `0 <= x_i <= 255` and `x_i` **cannot contain** leading zeros. For example, `"192.168.1.1"` and `"192.168.1.0"` are valid IPv4 addresses while `"192.168.01.1"`, `"192.168.1.00"`, and `"192.168@1.1"` are invalid IPv4 addresses.

**A valid IPv6** address is an IP in the form `"x_1:x_2:x_3:x_4:x_5:x_6:x_7:x_8"` where:

  * `1 <= x_i.length <= 4`
  * `x_i` is a **hexadecimal string** which may contain digits, lowercase English letter (`'a'` to `'f'`) and upper-case English letters (`'A'` to `'F'`).
  * Leading zeros are allowed in `x_i`.



For example, "`2001:0db8:85a3:0000:0000:8a2e:0370:7334"` and "`2001:db8:85a3:0:0:8A2E:0370:7334"` are valid IPv6 addresses, while "`2001:0db8:85a3::8A2E:037j:7334"` and "`02001:0db8:85a3:0000:0000:8a2e:0370:7334"` are invalid IPv6 addresses.

**Example 1:**
    
    
    **Input:** queryIP = "172.16.254.1"
    **Output:** "IPv4"
    **Explanation:** This is a valid IPv4 address, return "IPv4".
    

**Example 2:**
    
    
    **Input:** queryIP = "2001:0db8:85a3:0:0:8A2E:0370:7334"
    **Output:** "IPv6"
    **Explanation:** This is a valid IPv6 address, return "IPv6".
    

**Example 3:**
    
    
    **Input:** queryIP = "256.256.256.256"
    **Output:** "Neither"
    **Explanation:** This is neither a IPv4 address nor a IPv6 address.
    

**Constraints:**

  * `queryIP` consists only of English letters, digits and the characters `'.'` and `':'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0468_ValidateIpAddress_Approach1.java`](./Solution0468_ValidateIpAddress_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**EXPLANATION AND STEPS TO FOLLOW**

**Steps to Follow:**
1. Check for length ==0 .
2. check for IPV4 and IPV6.
3. return neither.

**Steps to Follow for IPV4:**
    x1.x2.x3.x4 where  0<=xi<=255 and no exceeding zeros should be there
   1. check whether . is at first idx or last idx.
    2. split on the basis of . (dot(.) is a regular expression so put \\ \\ before spliting)
       {String[] component=ip.split("\\\\.")}
    3. check if component length not equal to 4.
    4. check
      4.1 x1..x3.x4 (either comp.length()==0)
      4.2 0<=xi<=255 comp length is greater than 3.
      4.3 cannot have exceeding zeros 02.03.3.4 if (comp.charAt(0)==0 && comp.length()>1)
         [NOTE: 0.0.0.4 is valid but 00.1.2.0 is invalid]

     5. 0<=xi<=255 so only digits are allowed
        check if any character is out of digit

    6.now i am sure that its a digit only. convert it to Integer and check it should be in range (0-255)

  **Steps to Follow for IPV6:**
  mostly steps are same as of IPV4 some changes are :
  1. component length should be 8.
  2.  xi can be {a,b,c,d,e,f} and {A,B,C,D,E,F} and integers
      convert all to lower character and check is any character other than {a,b,c,d,e,f}
   Rest changes you can see on code very simple according to given IPV6\t

**CODE:**

**Complexity:**
`Time:O(N) and Space:O(1)[Big O notation]`

_Explanation source: [original post](https://leetcode.com/problems/validate-ip-address/solutions/1131696/)_

```java
import java.util.*;

import java.net.*;

public class Solution0468_ValidateIpAddress_Approach1 {

    public String validIPAddress(String IP) {
        try {
            return (InetAddress.getByName(IP) instanceof Inet6Address)
                ? "IPv6"
                : "IPv4";
        } catch (Exception e) {}
        return "Neither";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0468_ValidateIpAddress_Approach2.java`](./Solution0468_ValidateIpAddress_Approach2.java)

```java
import java.util.*;

import java.util.regex.Pattern;

public class Solution0468_ValidateIpAddress_Approach2 {

    String chunkIPv4 = "([0-9]|[1-9][0-9]|1[0-9][0-9]|2[0-4][0-9]|25[0-5])";
    Pattern pattenIPv4 = Pattern.compile(
        "^(" + chunkIPv4 + "\\.){3}" + chunkIPv4 + "$"
    );

    String chunkIPv6 = "([0-9a-fA-F]{1,4})";
    Pattern pattenIPv6 = Pattern.compile(
        "^(" + chunkIPv6 + "\\:){7}" + chunkIPv6 + "$"
    );

    public String validIPAddress(String IP) {
        if (pattenIPv4.matcher(IP).matches()) return "IPv4";
        return (pattenIPv6.matcher(IP).matches()) ? "IPv6" : "Neither";
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0468_ValidateIpAddress_Approach3.java`](./Solution0468_ValidateIpAddress_Approach3.java)

```java
import java.util.*;

public class Solution0468_ValidateIpAddress_Approach3 {

    public String validateIPv4(String IP) {
        String[] nums = IP.split("\\.", -1);
        for (String x : nums) {
            // Validate integer in range (0, 255):
            // 1. length of chunk is between 1 and 3
            if (x.length() == 0 || x.length() > 3) return "Neither";
            // 2. no extra leading zeros
            if (x.charAt(0) == '0' && x.length() != 1) return "Neither";
            // 3. only digits are allowed
            for (char ch : x.toCharArray()) {
                if (!Character.isDigit(ch)) return "Neither";
            }
            // 4. less than or equal to 255
            if (Integer.parseInt(x) > 255) return "Neither";
        }
        return "IPv4";
    }

    public String validateIPv6(String IP) {
        String[] nums = IP.split(":", -1);
        String hexdigits = "0123456789abcdefABCDEF";
        for (String x : nums) {
            // Validate hexadecimal in range (0, 2**16):
            // 1. at least one and not more than 4 hexdigits in one chunk
            if (x.length() == 0 || x.length() > 4) return "Neither";
            // 2. only hexdigits are allowed: 0-9, a-f, A-F
            for (Character ch : x.toCharArray()) {
                if (hexdigits.indexOf(ch) == -1) return "Neither";
            }
        }
        return "IPv6";
    }

    public String validIPAddress(String IP) {
        if (IP.chars().filter(ch -> ch == '.').count() == 3) {
            return validateIPv4(IP);
        } else if (IP.chars().filter(ch -> ch == ':').count() == 7) {
            return validateIPv6(IP);
        } else return "Neither";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0468_ValidateIpAddress_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0468_validate_ip_address/java/Solution0468_ValidateIpAddress_Approach1Test.java)
- [`Solution0468_ValidateIpAddress_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0468_validate_ip_address/java/Solution0468_ValidateIpAddress_Approach2Test.java)
- [`Solution0468_ValidateIpAddress_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0468_validate_ip_address/java/Solution0468_ValidateIpAddress_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
