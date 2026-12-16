[← Back to Backtracking](../../README.md)

# 🧩 #3348 — Smallest Divisible Digit Product II (Python)

## 📖 Problem Statement

You are given a string `num` which represents a **positive** integer, and an integer `t`.

A number is called **zero-free** if _none_ of its digits are 0.

Return a string representing the **smallest** **zero-free** number greater than or equal to `num` such that the **product of its digits** is divisible by `t`. If no such number exists, return `"-1"`.

**Example 1:**

**Input:** num = "1234", t = 256

**Output:** "1488"

**Explanation:**

The smallest zero-free number that is greater than 1234 and has the product of its digits divisible by 256 is 1488, with the product of its digits equal to 256.

**Example 2:**

**Input:** num = "12355", t = 50

**Output:** "12355"

**Explanation:**

12355 is already zero-free and has the product of its digits divisible by 50, with the product of its digits equal to 150.

**Example 3:**

**Input:** num = "11111", t = 26

**Output:** "-1"

**Explanation:**

No number greater than 11111 has the product of its digits divisible by 26.

**Constraints:**

  * `2 <= num.length <= 2 * 10^5`
  * `num` consists only of digits in the range `['0', '9']`.
  * `num` does not contain leading zeros.
  * `1 <= t <= 10^14`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3348_SmallestDivisibleDigitProductIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_3348_smallest_divisible_digit_product_ii/Solution3348_SmallestDivisibleDigitProductIi_Approach1_test.py) · [`Solution3348_SmallestDivisibleDigitProductIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_3348_smallest_divisible_digit_product_ii/Solution3348_SmallestDivisibleDigitProductIi_Approach2_test.py) · [`Solution3348_SmallestDivisibleDigitProductIi_Approach3_test.py`](../../../../../../test/python/backtracking/lc_3348_smallest_divisible_digit_product_ii/Solution3348_SmallestDivisibleDigitProductIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3348_SmallestDivisibleDigitProductIi_Approach1.py`](./Solution3348_SmallestDivisibleDigitProductIi_Approach1.py)

```python
class Solution3348_SmallestDivisibleDigitProductIi_Approach1:
    def smallestNumber(self, num: str, t: int) -> str:
        temp = t
        for i in range(2, 10):
            while temp % i == 0:
                temp //= i

        if temp > 1:
            return "-1"

        n = len(num)
        rem = [0] * (n + 1)
        rem[0] = t
        pos = n - 1

        num_list = list(num)
        for i in range(n):
            if num_list[i] == "0":
                pos = i
                break
            rem[i + 1] = rem[i] // math.gcd(rem[i], int(num_list[i]))

        if rem[n] == 1:
            return num

        for i in range(pos, -1, -1):
            while True:
                num_list[i] = chr(ord(num_list[i]) + 1)
                if num_list[i] > "9":
                    break

                t_now = rem[i] // math.gcd(rem[i], int(num_list[i]))
                k = 9

                for j in range(n - 1, i, -1):
                    while t_now % k != 0:
                        k -= 1
                    t_now //= k
                    num_list[j] = str(k)

                if t_now == 1:
                    return "".join(num_list)

        ans = []
        original_t = t
        for i in range(9, 1, -1):
            while original_t % i == 0:
                ans.append(str(i))
                original_t //= i

        ans_str = "".join(ans)
        padding = max(n + 1 - len(ans_str), 0)
        ans_str += "1" * padding

        return ans_str[::-1]
```

### 🐍 Python 2: 125ms | Beats 32.76% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3348_SmallestDivisibleDigitProductIi_Approach2.py`](./Solution3348_SmallestDivisibleDigitProductIi_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Factorize `t` into counts of `2`, `3`, `5`, and `7`.
2. If `t` still has a remainder greater than `1`, return `"-1"`.
3. Precompute a small DP table that tells us the minimum digits needed to cover any required amount of `2`s and `3`s.
4. Precompute how much each digit from `0` to `9` contributes to the prime factors.
5. Check whether `num` itself is already valid and zero-free.
6. If not, scan from right to left and try increasing one digit.
7. For each candidate replacement digit, check whether the remaining suffix can still satisfy the factor requirements.
8. If yes, build the suffix greedily using the smallest possible digits.
9. If no position works, build a longer valid string from scratch.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-divisible-digit-product-ii/solutions/8446429/)_

```python
class Solution3348_SmallestDivisibleDigitProductIi_Approach2:
    def smallestNumber(self, num: str, t: int) -> str:
        req2 = req3 = req5 = req7 = 0
        temp = t
        while temp % 2 == 0:
            temp //= 2
            req2 += 1
        while temp % 3 == 0:
            temp //= 3
            req3 += 1
        while temp % 5 == 0:
            temp //= 5
            req5 += 1
        while temp % 7 == 0:
            temp //= 7
            req7 += 1
        if temp > 1: return "-1"

        dp = [[float('inf')] * 40 for _ in range(60)]
        dp[0][0] = 0

        trans = [(1, 0), (0, 1), (2, 0), (1, 1), (3, 0), (0, 2)]
        for i in range(60):
            for j in range(40):
                if dp[i][j] == float('inf'):
                    continue
                for d2, d3 in trans:
                    ni = min(59, i + d2)
                    nj = min(39, j + d3)
                    dp[ni][nj] = min(dp[ni][nj], dp[i][j] + 1)

        for i in range(59, -1, -1):
            for j in range(39, -1, -1):
                if i < 59:
                    dp[i][j] = min(dp[i][j], dp[i + 1][j])
                if j < 39:
                    dp[i][j] = min(dp[i][j], dp[i][j + 1])

        F2 = [0, 0, 1, 0, 2, 0, 1, 0, 3, 0]
        F3 = [0, 0, 0, 1, 0, 0, 1, 0, 0, 2]
        F5 = [0, 0, 0, 0, 0, 1, 0, 0, 0, 0]
        F7 = [0, 0, 0, 0, 0, 0, 0, 1, 0, 0]

        n = len(num)
        has_zero = False
        first_zero = n
        for idx, char in enumerate(num):
            if char == '0':
                has_zero = True
                first_zero = idx
                break

        if not has_zero:
            r2, r3, r5, r7 = req2, req3, req5, req7
            for char in num:
                d = int(char)
                r2 = max(0, r2 - F2[d])
                r3 = max(0, r3 - F3[d])
                r5 = max(0, r5 - F5[d])
                r7 = max(0, r7 - F7[d])
            if r2 == 0 and r3 == 0 and r5 == 0 and r7 == 0:
                return num

        limit = min(n - 1, first_zero)
        p2 = p3 = p5 = p7 = 0
        for i in range(limit):
            d = int(num[i])
            p2 += F2[d]
            p3 += F3[d]
            p5 += F5[d]
            p7 += F7[d]

        for i in range(limit, -1, -1):
            start_d = int(num[i]) + 1
            for d in range(start_d, 10):
                n2 = max(0, req2 - p2 - F2[d])
                n3 = max(0, req3 - p3 - F3[d])
                n5 = max(0, req5 - p5 - F5[d])
                n7 = max(0, req7 - p7 - F7[d])
                L = n - 1 - i

                if n7 + n5 + dp[n2][n3] <= L:
                    ans_list = list(num[:i]) + [str(d)]
                    rem2, rem3, rem5, rem7 = n2, n3, n5, n7
                    for pos in range(L):
                        for x in range(1, 10):
                            nn2 = max(0, rem2 - F2[x])
                            nn3 = max(0, rem3 - F3[x])
                            nn5 = max(0, rem5 - F5[x])
                            nn7 = max(0, rem7 - F7[x])
                            if nn7 + nn5 + dp[nn2][nn3] <= L - 1 - pos:
                                ans_list.append(str(x))
                                rem2, rem3, rem5, rem7 = nn2, nn3, nn5, nn7
                                break
                    return "".join(ans_list)

            if i > 0:
                d = int(num[i - 1])
                p2 -= F2[d]
                p3 -= F3[d]
                p5 -= F5[d]
                p7 -= F7[d]

        min_len_needed = req7 + req5 + dp[req2][req3]
        M = max(n + 1, min_len_needed)
        ans_list = []
        rem2, rem3, rem5, rem7 = req2, req3, req5, req7

        for pos in range(M):
            for x in range(1, 10):
                nn2 = max(0, rem2 - F2[x])
                nn3 = max(0, rem3 - F3[x])
                nn5 = max(0, rem5 - F5[x])
                nn7 = max(0, rem7 - F7[x])
                if nn7 + nn5 + dp[nn2][nn3] <= M - 1 - pos:
                    ans_list.append(str(x))
                    rem2, rem3, rem5, rem7 = nn2, nn3, nn5, nn7
                    break
        return "".join(ans_list)
```

### 🐍 Python 3: Easy Python Explanation + Video 🔥🔥🔥🔥🔥🔥🔥 — [`Solution3348_SmallestDivisibleDigitProductIi_Approach3.py`](./Solution3348_SmallestDivisibleDigitProductIi_Approach3.py)

```python
def m(x: int) -> int:
    return x if x > 0 else 0


def min_length_needed(remaining_primes: dict[int, int]) -> int:
    # I take as many 9s as I can
    result = m(remaining_primes[3]) // 2
    # I take as many 8s as I can
    result += m(remaining_primes[2]) // 3
    # I take as many 7s as I can
    result += m(remaining_primes[7])
    # I take as many 6s as I can
    result += min(m(remaining_primes[2]) % 3, m(remaining_primes[3]) % 2)
    # I take as many 5s as I can
    result += m(remaining_primes[5])
    # I take as many 4s as I can
    result += (
        m(remaining_primes[2]) % 3 - min(m(remaining_primes[2]) % 3, m(remaining_primes[3]) % 2)
    ) // 2
    # I take as many 3s as I can
    result += (
        m(remaining_primes[3]) % 2 - min(m(remaining_primes[2]) % 3, m(remaining_primes[3]) % 2)
    )
    # I take as many 2s as I can
    result += (
            m(remaining_primes[2]) % 3 - min(m(remaining_primes[2]) % 3, m(remaining_primes[3]) % 2)
    ) % 2

    return result


assert min_length_needed({2: 0, 3: 0, 5: 0, 7: 0}) == 0
assert min_length_needed({2: 1, 3: 1, 5: 1, 7: 1}) == 3
assert min_length_needed({2: 0, 3: 1, 5: 1, 7: 1}) == 3
assert min_length_needed({2: 3, 3: 0, 5: 0, 7: 0}) == 1
assert min_length_needed({2: 3, 3: 2, 5: 0, 7: 0}) == 2


class Solution3348_SmallestDivisibleDigitProductIi_Approach3:
    def smallestNumber(self, num: str, t: int) -> str:
        ## Find the "kind of prime factorisation" of t (log(t))
        t_copy: int = t
        t_kinda_primes: dict[int, int] = defaultdict(int)
        for i in range(9, 1, -1):
            while t_copy % i == 0:
                t_kinda_primes[i] += 1
                t_copy //= i
        if t_copy != 1:
            # it means t is divisible by a prime number greater than 11
            return "-1"

        ## Find the optimal string if we didn't care about num (O(n))
        optimal_string: str = (
            "1" * (len(num) - sum(t_kinda_primes.values())) +
            "2" * t_kinda_primes[2] +
            "3" * t_kinda_primes[3] +
            "4" * t_kinda_primes[4] +
            "5" * t_kinda_primes[5] +
            "6" * t_kinda_primes[6] +
            "7" * t_kinda_primes[7] +
            "8" * t_kinda_primes[8] +
            "9" * t_kinda_primes[9]
        )
        if len(optimal_string) > len(num) or optimal_string > num:
            # - if len(optimal_string) > len(num) it means that we are in a scenario where maybe t 7*7*7 and num = 1
            # - the second if statement is optimal_string > num and that means len(optimal_string) == len(num) and
            # if optimal_string > num then optimal_string is the answer because optimal_string is the smallest
            # number we can get such that multiplying all its digits get us t
            return optimal_string

        ## Get rid of the 0s in num (O(n))
        num_l: list[int] = [int(d) for d in num]
        n: len(num_l) = len(num_l)
        for i in range(n):
            if num_l[i] == 0:
                # 509 -> 511
                for j in range(i, n):
                    num_l[j] = 1
                break

        ## Get product of integers in num mod t (O(n))
        product: int = 1
        for i in range(n):
            product *= num_l[i]
            product %= t
            if product == 0:
                return "".join(map(str, num_l))

        ## Brute-forcing won't work if done incorrectly
        # num = 6777277777 and t = 2*7**9 => the answer is obviously 7777277777

        # Claim: I can ignore up to the first n - sum(t_kinda_primes.values()) - 1 digits of num
        # num = 164523156151121321231111, t = 7*7*7 => 164523156151121321231777 works
        # num = 164523156151121321231888, t = 7*7*7 => 164523156151121321231777 doesn't work but
        #                                              164523156151121321232777
        # num = 0999999999999999999999888, t = 7*7*7 => 1111111111111111111111777 works
        #                                               this is just "1" + optimal_string

        ## Let's find this "shortest suffix" I can look at (O(n))
        num_l.insert(0, 0)  # O(n)
        n = len(num_l)
        mid: int = -1  # when do I start caring about changing the digits
        for i in range(n - sum(t_kinda_primes.values()) - 1, -1, -1):
            if num_l[i] != 9:
                mid = i
                break
        if mid == -1:
            return "1" + optimal_string

        ## From now on we only have to care about num_l[mid:]
        t_copy: int = t
        t_primes: dict[int, int] = defaultdict(int)
        for i in [2, 3, 5, 7]:
            while t_copy % i == 0:
                t_primes[i] += 1
                t_copy //= i

        product_up_to_mid: int = 1
        remaining_primes: dict[int, int] = t_primes.copy()
        for i in range(1, mid):
            product_up_to_mid *= num_l[i]
            product_up_to_mid %= t
            if num_l[i] in [2, 3, 5, 7]:
                remaining_primes[num_l[i]] = max(0, remaining_primes[num_l[i]] - 1)
            elif num_l[i] == 4:
                remaining_primes[2] = max(0, remaining_primes[2] - 2)
            elif num_l[i] == 6:
                remaining_primes[2] = max(0, remaining_primes[2] - 1)
                remaining_primes[3] = max(0, remaining_primes[3] - 1)
            elif num_l[i] == 8:
                remaining_primes[2] = max(0, remaining_primes[2] - 3)
            elif num_l[i] == 9:
                remaining_primes[3] = max(0, remaining_primes[3] - 2)

        ## I know what primes I need to "add" to get t. I know which part of num I can ignore.
        ## And so maybe the brute force will be more legitimate.

        def dfs(idx: int, free: bool) -> bool:
            ## if returns True, I found a number bigger than num the digits of which multiply to t
            if min_length_needed(remaining_primes) > n - idx:
                return False
            nonlocal product_up_to_mid
            if idx == n:
                return product_up_to_mid == 0
            for digit in range(1 if idx != 0 else 0, 10):
                if not free and digit < num_l[idx]:
                    # invalid change (for example num = 097 and idx = 2 and digit = 6)
                    continue

                # update remaining_primes
                if digit in [2, 3, 5, 7]:
                    remaining_primes[digit] -= 1
                elif digit == 4:
                    remaining_primes[2] -= 2
                elif digit == 6:
                    remaining_primes[2] -= 1
                    remaining_primes[3] -= 1
                elif digit == 8:
                    remaining_primes[2] -= 3
                elif digit == 9:
                    remaining_primes[3] -= 2

                old_num_l_idx: int = num_l[idx]
                old_product_up_to_mid: int = product_up_to_mid
                num_l[idx] = digit
                product_up_to_mid = (product_up_to_mid * digit) % t if digit != 0 else product_up_to_mid

                if dfs(idx + 1, free or digit > old_num_l_idx):
                    return True

                product_up_to_mid = old_product_up_to_mid
                num_l[idx] = old_num_l_idx

                # update remaining_primes
                if digit in [2, 3, 5, 7]:
                    remaining_primes[digit] += 1
                elif digit == 4:
                    remaining_primes[2] += 2
                elif digit == 6:
                    remaining_primes[2] += 1
                    remaining_primes[3] += 1
                elif digit == 8:
                    remaining_primes[2] += 3
                elif digit == 9:
                    remaining_primes[3] += 2
            return False

        dfs(mid, False)

        if num_l[0] == 0:
            # 097 -> 098
            return "".join(str(ch) for ch in num_l[1:])
        # 097 -> 115
        return "".join(str(ch) for ch in num_l)


if __name__ == "__main__":
    solution: Solution = Solution3348_SmallestDivisibleDigitProductIi_Approach3()

    assert solution.smallestNumber(num = "11111", t = 26) == "-1"
    assert solution.smallestNumber(num = "1", t = 8) == "8"
    assert solution.smallestNumber(num = "1234", t = 256) == "1488"
    # 256 = 4*8*8 so optimal_string is 488 but the answer cannot be 488 because 488 < 1234
    # so maybe I could just add a 1 at the beginning and then 1488 > 1234
    assert solution.smallestNumber(num = "12355", t = 50) == "12355"

    assert solution.smallestNumber(num = "164523156151121321231111", t = 7*7*7) == "164523156151121321231777"
    assert solution.smallestNumber(num = "6777277777", t = 2*7**9) == "6777777777"
    assert solution.smallestNumber(num = "4321", t = 256) == "4388"
    assert solution.smallestNumber(num = "50", t = 1) == "51"
    assert solution.smallestNumber(num = "50", t = 2) == "52"
    assert solution.smallestNumber(num = "50", t = 5) == "51"
```
