<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #735 — Asteroid Collision

### *Stacks & Queues · Array, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#735** | 🟡 Medium | Array, Stack, Simulation | [`Solution0735_AsteroidCollision_Approach1.java`](./Solution0735_AsteroidCollision_Approach1.java) · [`Solution0735_AsteroidCollision_Approach2.java`](./Solution0735_AsteroidCollision_Approach2.java) | [Open Problem](https://leetcode.com/problems/asteroid-collision/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are given an array `asteroids` of integers representing asteroids in a row. The indices of the asteroid in the array represent their relative position in space.

For each asteroid, the absolute value represents its size, and the sign represents its direction (positive meaning right, negative meaning left). Each asteroid moves at the same speed.

Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will explode. If both are the same size, both will explode. Two asteroids moving in the same direction will never meet.

**Example 1:**
    
    
    **Input:** asteroids = [5,10,-5]
    **Output:** [5,10]
    **Explanation:** The 10 and -5 collide resulting in 10. The 5 and 10 never collide.
    

**Example 2:**
    
    
    **Input:** asteroids = [8,-8]
    **Output:** []
    **Explanation:** The 8 and -8 collide exploding each other.
    

**Example 3:**
    
    
    **Input:** asteroids = [10,2,-5]
    **Output:** [10]
    **Explanation:** The 2 and -5 collide resulting in -5. The 10 and -5 collide resulting in 10.
    

**Example 4:**
    
    
    **Input:** asteroids = [3,5,-6,2,-1,4]​​​​​​​
    **Output:** [-6,2,4]
    **Explanation:** The asteroid -6 makes the asteroid 3 and 5 explode, and then continues going left. On the other side, the asteroid 2 destroys -1. Since 2 and 4 are both moving right, they never collide.
    

**Constraints:**

  * `2 <= asteroids.length <= 10^4`
  * `-1000 <= asteroids[i] <= 1000`
  * `asteroids[i] != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using stack to keep asteroids — [`Solution0735_AsteroidCollision_Approach1.java`](./Solution0735_AsteroidCollision_Approach1.java)

#### 📝 Explanation

**Intuition**

Using stack to keep asteroids

**Solution Video**

**[⭐️ Asteroid Collision video is available from here](https://youtu.be/St0taUTgneM)**

Thank you for your support!

---

**Approach**

This is based on Python code. Other might be different a bit.

1. Initialize an empty list called `res` to store the final result.

2. Iterate through each element `a` in the `asteroids` list.

3. Check the current asteroid `a` and the last asteroid in the `res` list (if it exists) to determine whether there will be a collision or not.

4. The while loop `while res and a < 0 < res[-1]:` checks if the `res` list is not empty and if the current asteroid `a` is negative (moving left) while the last asteroid in `res` (`res[-1]`) is positive (moving right). This condition represents the potential for a collision.

5. If there's a potential collision, we need to resolve it:

   - If the magnitude of the current asteroid `a` is greater than the last asteroid's magnitude in `res` (`-a > res[-1]`), then the current asteroid will destroy the last asteroid in `res`. So, we pop the last asteroid from `res` using `res.pop()`.

   - If the magnitude of the current asteroid `a` is equal to the last asteroid's magnitude in `res` (`-a == res[-1]`), both asteroids will collide and destroy each other. So, we pop the last asteroid from `res` using `res.pop()`.

   - If neither of the above conditions is met, it means the current asteroid `a` will pass safely without any collision, and we break out of the while loop.

6. If the while loop finishes without encountering a collision, i.e., the current asteroid `a` is not destroyed by any other asteroid in `res`, we add the current asteroid `a` to the `res` list using `res.append(a)`.

7. Continue the iteration until all asteroids have been processed.

8. Finally, return the `res` list, which contains the asteroids that survived the collisions.

The algorithm efficiently handles asteroid collisions and returns the result with only the remaining asteroids after all collisions have been resolved.

**Complexity**

- Time complexity: O(N)
N is the number of elements in the asteroids list. The for loop iterates through each asteroid once, and each iteration performs constant-time operations. The while loop inside the for loop can execute at most once per iteration. Overall, the code performs linear-time operations for each asteroid, resulting in a linear time complexity.

- Space complexity: O(N)
N is the number of elements in the asteroids list. The res list is the primary data structure that grows linearly with the number of asteroids. In the worst case, the res list will store all the asteroids if there are no collisions. So, the space complexity depends on the size of the input list asteroids.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ #605 - Can Place Flowers is available from here](https://youtu.be/VK0siutcv0Q)**

_Explanation source: [original post](https://leetcode.com/problems/asteroid-collision/solutions/5756593/)_

```java
import java.util.*;

public class Solution0735_AsteroidCollision_Approach1 {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        
        for (int a : asteroids) {
            if (a > 0) {
                stack.push(a);
            } else {
                while (!stack.isEmpty() && stack.peek() > 0 && stack.peek() < -a) {
                    stack.pop();
                }

                if (stack.isEmpty() || stack.peek() < 0)  {
                    stack.push(a);
                }

                if (stack.peek() == -a) {
                    stack.pop();
                }
            }
        }

        int[] res = new int[stack.size()];
        int i = stack.size() - 1;

        while(!stack.isEmpty()) {
            res[i--] = stack.pop();
        }

        return res;   
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0735_AsteroidCollision_Approach2.java`](./Solution0735_AsteroidCollision_Approach2.java)

```java
import java.util.*;

public class Solution0735_AsteroidCollision_Approach2 {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        int index = 0;
        
        while(index < asteroids.length) {
            int a = asteroids[index];
            if(stack.isEmpty()) {
                stack.push(a);
                index++;
            } else {
                if(stack.peek() > 0 && a < 0) {
                    if(Math.abs(stack.peek()) > Math.abs(a)) {
                        index++;
                    } else if(Math.abs(stack.peek()) < Math.abs(a)) {
                        stack.pop();
                    } else {
                        index++;
                        stack.pop();
                    }
                } else {
                    stack.push(a);
                    index++;
                }
            }
        }
        
        int[] res = new int[stack.size()];
        for(int i=res.length-1; i>=0 ;i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0735_AsteroidCollision_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0735_asteroid_collision/java/Solution0735_AsteroidCollision_Approach1Test.java)
- [`Solution0735_AsteroidCollision_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0735_asteroid_collision/java/Solution0735_AsteroidCollision_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
