<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1344 — Angle Between Hands of a Clock

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1344** | 🟡 Medium | Math | [`Solution1344_AngleBetweenHandsOfAClock_Approach1.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach1.java) · [`Solution1344_AngleBetweenHandsOfAClock_Approach2.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach2.java) · [`Solution1344_AngleBetweenHandsOfAClock_Approach3.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach3.java) | [Open Problem](https://leetcode.com/problems/angle-between-hands-of-a-clock/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two numbers, `hour` and `minutes`, return _the smaller angle (in degrees) formed between the_`hour` _and the_`minute` _hand_.

Answers within `10^-5` of the actual value will be accepted as correct.

**Example 1:**

![](./images/lc_1344_angle_between_hands_of_a_clock_img1.png)
    
    
    **Input:** hour = 12, minutes = 30
    **Output:** 165
    

**Example 2:**

![](./images/lc_1344_angle_between_hands_of_a_clock_img2.png)
    
    
    **Input:** hour = 3, minutes = 30
    **Output:** 75
    

**Example 3:**

![](./images/lc_1344_angle_between_hands_of_a_clock_img3.png)
    
    
    **Input:** hour = 3, minutes = 15
    **Output:** 7.5
    

**Constraints:**

  * `1 <= hour <= 12`
  * `0 <= minutes <= 59`

---

## ☕ Java Solutions

### 💡 Approach 1: Trigonometry | Modular Time Approach | Beats 100% — [`Solution1344_AngleBetweenHandsOfAClock_Approach1.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach1.java)

#### 📝 Explanation

**Approach 1: Modular Time**

---

**Intuition**

Any given time $x$ can be represented with a $coordinate$, so we're going to look at it on a graph.

- The $x$ and $y$ coordinates are between $0$ and $12$ representing the $hour~hand$ and $minute~hand$ respectively.

**For example**

* $\text{12:00,~12:30,}$ and $\text{12:45}$ can be represented as:

<div align=center>

</div>

Since the clock moves at a constant speed, the $first~hour$ can be represented by the line:

$$
\begin{aligned}
y=12x
\end{aligned}
$$

---

For every hour, the minute hand returns to zero, so the graph becomes:

$$
\begin{aligned}
y=12x \text{~mod~}12
\end{aligned}
$$

<div align=center>

</div>

---

**Hour Hand**

The hour hand moves by $1$ unit per hour.

To plot time in hours $(x)$ on the coordinate grid, we represent the input time in decimal form:

$$
\begin{aligned}
x = hour + \frac{minutes}{60}
\end{aligned}
$$

<div align=center>

</div>

> The points where two equations intersects are the times when are the hour and minute hands of a clock are superimposed (the angle is zero).

---

**Hour Hand vs Minute Hand**

If we count the raw number of minutes that have passed since the initial time, $\text{12:00}$, against the hours, we know that the minute hand moves $11$ times faster.

<div align=center>

</div>

We wrap it back using modulo to find the actual distance between the clock hands.

$$
\begin{aligned}
diff=11x~~\text{mod}~~12
\end{aligned}
$$

---

**Angle Between Hands**

Let $Hour = 2$, $Min=0$:

$$
\begin{aligned}

\therefore x=2

\end{aligned}
$$

Compute the $unit~difference$:

$$
\begin{aligned}

\text{diff}_1 &=11x \text{~~mod~~} 12&&&\text{diff}_2 &=12-\text{diff}_1\\
&=(11\times2) \text{~mod~} 12&&&\text{diff}_2&=10\\
\text{diff}_1&=\boxed{2}\\

\\

\end{aligned}
$$

<div align=center>

</div>

The angle between adjacent hour marks is simply $\frac{360}{12}=30^\circ$.

So we multiply it by the minimum difference to find the actual angle:

$$
\begin{aligned}

result=2\times30^\circ\boxed{=60^\circ}

\end{aligned}
$$

---

Let $Hour = 7$, $Min=15$:

$$
\begin{aligned}

\therefore x=7.25

\end{aligned}
$$

Compute the $unit~difference$:

$$
\begin{aligned}

\text{diff}_1 &=11x \text{~~mod~~} 12&&&\text{diff}_2 &=12-\text{diff}_1\\
&=(11\times7.25) \text{~mod~} 12&&&\text{diff}_2&=\boxed{4.25}\\
\text{diff}_1&=7.75\\

\\

\end{aligned}
$$
<div align=center>

</div>

$$
\begin{aligned}

result=4.25\times30^\circ\boxed{=127.5^\circ}

\end{aligned}
$$

---

**Approach 2: Trigonometry**

<details>
  <summary>Show Explanation</summary>

**The Angular difference θ**

- $x$ represents the exact time in hours expressed in decimal form.

$$
\begin{aligned}
x=\text{hour} + \frac{\text{minutes}}{60}
\end{aligned}
$$

- $11x$ is the raw, un-wrapped distance between the minute and hour hands measured in hour units.

- The angle between two adjacent $hour~mark$ is $30^\circ$.

Thus, the unwrapped angular difference $\theta$ between two hand for any given $hour$ and $minute$:

$$
\begin{aligned}
\theta &= 11 \times \left(\text{hour} + \frac{\text{minutes}}{60}\right) \times 30^\circ\\
&= 11 \times (30^\circ \times \text{hour} + 0.5^\circ \times \text{minutes})\\
\theta &= \boxed{330^\circ \times \text{hour} + 5.5^\circ \times \text{minutes}}
\end{aligned}
$$

---

**Trigometric Reduction**

When tracking the hands over time, the raw relative $angle~difference~(\theta)$ accumulates continuously.

In $modular~arithmetic$, two angles are congruent modulo $360^\circ$ if their difference is an integer multiple of $360^\circ$:

$$
\begin{aligned}
\theta_1 \equiv \theta_2 \pmod{360^\circ}
\end{aligned}
$$

---

**Cosine Equivalence**

Instead of using $modular~arithmetic$, we can utilize the $cosine$ function, which naturally honors this equivalence because it is periodic with a period of $2\pi$ radians ($360^\circ$):

$$
\begin{aligned}
\cos(\theta) = \cos(\theta + 360^\circ \cdot k), \quad k \in \mathbb{Z}
\end{aligned}
$$

This identity forces angle above $360^\circ$ to instantly collapse into its base congruent representative between $0^\circ$ and $360^\circ$.

---

$Cosine$ also possesses a reflective symmetry across the $x-axis$:

$$
\begin{aligned}
\cos(\theta) = \cos(360^\circ - \theta)
\end{aligned}
$$

For example:
- Angle of $200^\circ$ produces the exact same cosine value as an angle of $160^\circ$.

---

**Arccosine Inversion**

Any smaller angle difference is than $180^\circ$, so the results must be less than $180^\circ$.

Conveniently, we can apply the $inverse~cosine$ or $arccosine~function$.

Since $\cos^{-1}(\theta)$ is defined strictly as a one-to-one mapping that outputs values within the principal interval:

$$
\begin{aligned}
[0, 180^\circ]
\end{aligned}
$$

---
Note that built-in $trigonometric$ functions uses $radian$ as input:

Hence, we are required to use constant factors to convert $degrees$ to $radians$, then vise-versa:
$$
\begin{aligned}
\text{rad} &= \text{deg} \times \frac{\pi}{180^\circ}&&&\text{deg} &= \text{rad} \times \frac{180^\circ}{\pi} &&&\\
&\approx \text{deg} \times 0.0174532925&&&&= \text{rad} \times 57.2957795^\circ &&&

\end{aligned}
$$

</details>

> This  algorithm runs in constant time but might still be magnitude slower than arithmetic approach, because $trig$ functions are computationally expensive.

---

**Time Complexity:** $O(1)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/angle-between-hands-of-a-clock/solutions/8340710/)_

```java
import java.util.*;

public class Solution1344_AngleBetweenHandsOfAClock_Approach1 {
public:
    double angleClock(int hour, int minutes) {
        double x = hour + minutes / 60.0;
        double diff = fmod(11.0 * x, 12.0);
        return min(diff, 12.0 - diff) * 30.0;
    }
};
```

### 💡 Approach 2: 🐧Beats 100% | Clock Angles Made Easy | With Dry Run  — [`Solution1344_AngleBetweenHandsOfAClock_Approach2.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach2.java)

#### 📝 Explanation

**Intuition**

The minute hand and hour hand move at different speeds on the clock.

* The **minute hand** covers **360° in 60 minutes**, so it moves **6° every minute**.
* The **hour hand** covers **360° in 12 hours**, so it moves **30° every hour**.

A common mistake is to assume the hour hand stays fixed at an hour mark. In reality, it moves continuously as the minutes pass.

For example, at **3:30**, the hour hand is not exactly at 3. It has already moved halfway toward 4.

So, we first find the exact positions of both hands, then compute the absolute difference between their angles. Since a circle forms two angles between any two rays, we return the smaller of:

* the direct angle difference
* the remaining angle in the circle (`360 - difference`)

This gives the smallest angle formed between the hour and minute hands.

**Approach**

1. Calculate the angle made by the **hour hand** from 12 o'clock.

   * Each hour contributes `30°`.
   * Each minute contributes an additional `0.5°` because the hour hand keeps moving.
   * Formula:

2. Calculate the angle made by the **minute hand** from 12 o'clock.

   * Each minute contributes `6°`.
   * Formula:

3. Find the absolute difference between the two angles:

4. Since there are two possible angles between the hands on a circle, return the smaller one:

5. The resulting value is the smallest angle formed between the hour and minute hands.

**Dry Run**

**Input**

**Step 1: Calculate Hour Hand Angle**

**Step 2: Calculate Minute Hand Angle**

**Step 3: Find Absolute Difference**

**Step 4: Find the Smaller Angle**

**Output**

**Complexity**

- Time complexity: O(1)
- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/angle-between-hands-of-a-clock/solutions/8340842/)_

```java
import java.util.*;

public class Solution1344_AngleBetweenHandsOfAClock_Approach2 {
    public double angleClock(int hour, int minutes) {
        double hourAngle = (hour % 12) * 30 + minutes * 0.5;
        double minuteAngle = minutes * 6;

        double diff = Math.abs(hourAngle - minuteAngle);

        return Math.min(diff, 360 - diff);
    }
}
```

### 💡 Approach 3: Simple Math | video solution availalbe — [`Solution1344_AngleBetweenHandsOfAClock_Approach3.java`](./Solution1344_AngleBetweenHandsOfAClock_Approach3.java)

#### 📝 Explanation

**Intuition**

**Approach**

1. compute the angle at which the minute hand is present.
- angle in 1 minute = 360/60 = 6 degree
- minuteAngle = 6* minutes
2. compute the angle at which the hour hand is present.
- angle in 1 hour = 360/12 = 30 degree
- angle in 1 minute = 360/720 = 0.5 degree
- hourAngle = 30* (hours%12) + 0.5 * minutes
3. now find the difference in angles, diff = abs(minuteAngle , hourAngle)
4. return the min angle, min(diff, 360-diff)

_Explanation source: [original post](https://leetcode.com/problems/angle-between-hands-of-a-clock/solutions/8340852/)_

```java
import java.util.*;

public class Solution1344_AngleBetweenHandsOfAClock_Approach3 {
    public double angleClock(int hour, int minutes) {
        double minuteAngle = 6.0 * minutes;
        double hourAngle = 30.0 * (hour % 12) + 0.5 * minutes;

        double diff = Math.abs(hourAngle - minuteAngle);

        return Math.min(diff, 360.0 - diff);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1344_AngleBetweenHandsOfAClock_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1344_angle_between_hands_of_a_clock/java/Solution1344_AngleBetweenHandsOfAClock_Approach1Test.java)
- [`Solution1344_AngleBetweenHandsOfAClock_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1344_angle_between_hands_of_a_clock/java/Solution1344_AngleBetweenHandsOfAClock_Approach2Test.java)
- [`Solution1344_AngleBetweenHandsOfAClock_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1344_angle_between_hands_of_a_clock/java/Solution1344_AngleBetweenHandsOfAClock_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
