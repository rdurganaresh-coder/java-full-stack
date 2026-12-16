[← Back to Design & Data Structures](../../README.md)

# 🧩 #2241 — Design an ATM Machine (Python)

## 📖 Problem Statement

There is an ATM machine that stores banknotes of `5` denominations: `20`, `50`, `100`, `200`, and `500` dollars. Initially the ATM is empty. The user can use the machine to deposit or withdraw any amount of money.

When withdrawing, the machine prioritizes using banknotes of **larger** values.

  * For example, if you want to withdraw `$300` and there are `2` `$50` banknotes, `1` `$100` banknote, and `1` `$200` banknote, then the machine will use the `$100` and `$200` banknotes.
  * However, if you try to withdraw `$600` and there are `3` `$200` banknotes and `1` `$500` banknote, then the withdraw request will be rejected because the machine will first try to use the `$500` banknote and then be unable to use banknotes to complete the remaining `$100`. Note that the machine is **not** allowed to use the `$200` banknotes instead of the `$500` banknote.



Implement the ATM class:

  * `ATM()` Initializes the ATM object.
  * `void deposit(int[] banknotesCount)` Deposits new banknotes in the order `$20`, `$50`, `$100`, `$200`, and `$500`.
  * `int[] withdraw(int amount)` Returns an array of length `5` of the number of banknotes that will be handed to the user in the order `$20`, `$50`, `$100`, `$200`, and `$500`, and update the number of banknotes in the ATM after withdrawing. Returns `[-1]` if it is not possible (do **not** withdraw any banknotes in this case).



**Example 1:**
    
    
    **Input**
    ["ATM", "deposit", "withdraw", "deposit", "withdraw", "withdraw"]
    [[], [[0,0,1,2,1]], [600], [[0,1,0,1,1]], [600], [550]]
    **Output**
    [null, null, [0,0,1,0,1], null, [-1], [0,1,0,0,1]]
    
    **Explanation**
    ATM atm = new ATM();
    atm.deposit([0,0,1,2,1]); // Deposits 1 $100 banknote, 2 $200 banknotes,
                              // and 1 $500 banknote.
    atm.withdraw(600);        // Returns [0,0,1,0,1]. The machine uses 1 $100 banknote
                              // and 1 $500 banknote. The banknotes left over in the
                              // machine are [0,0,0,2,0].
    atm.deposit([0,1,0,1,1]); // Deposits 1 $50, $200, and $500 banknote.
                              // The banknotes in the machine are now [0,1,0,3,1].
    atm.withdraw(600);        // Returns [-1]. The machine will try to use a $500 banknote
                              // and then be unable to complete the remaining $100,
                              // so the withdraw request will be rejected.
                              // Since the request is rejected, the number of banknotes
                              // in the machine is not modified.
    atm.withdraw(550);        // Returns [0,1,0,0,1]. The machine uses 1 $50 banknote
                              // and 1 $500 banknote.

**Constraints:**

  * `banknotesCount.length == 5`
  * `0 <= banknotesCount[i] <= 10^9`
  * `1 <= amount <= 10^9`
  * At most `5000` calls **in total** will be made to `withdraw` and `deposit`.
  * At least **one** call will be made to each function `withdraw` and `deposit`.
  * Sum of `banknotesCount[i]` in all deposits doesn't exceed `10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2241_DesignAnAtmMachine_test.py`](../../../../../../test/python/design/lc_2241_design_an_atm_machine/Solution2241_DesignAnAtmMachine_test.py)

### 🐍 Python 1: Easy Python Solution — [`Solution2241_DesignAnAtmMachine.py`](./Solution2241_DesignAnAtmMachine.py)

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

_Explanation source: [original post](https://leetcode.com/problems/design-an-atm-machine/solutions/7240336/)_

```python
class ATM:

    def __init__(self):
        self.notes = [0 for _ in range(5)]

    def deposit(self, banknotesCount: List[int]) -> None:
        for i in range(5):
            self.notes[i] += banknotesCount[i]

    def withdraw(self, amount: int) -> List[int]:
        rq = [0 for _ in range(5)]
        if amount >= 500:
            nr = amount // 500
            rq[4] = min(nr, self.notes[4])
            amount -= rq[4]*500
        if amount >= 200:
            nr = amount // 200
            rq[3] = min(nr, self.notes[3])
            amount -= rq[3]*200
        if amount >= 100:
            nr = amount // 100
            rq[2] = min(nr, self.notes[2])
            amount -= rq[2]*100
        if amount >= 50:
            nr = amount // 50
            rq[1] = min(nr, self.notes[1])
            amount -= rq[1]*50
        if amount >= 20:
            nr = amount // 20
            rq[0] = min(nr, self.notes[0])
            amount -= rq[0]*20
        if amount > 0:
            return [-1]
        for i in range(5):
            self.notes[i] -= rq[i]
        return rq


# Your ATM object will be instantiated and called as such:
# obj = ATM()
# obj.deposit(banknotesCount)
# param_2 = obj.withdraw(amount)
```
