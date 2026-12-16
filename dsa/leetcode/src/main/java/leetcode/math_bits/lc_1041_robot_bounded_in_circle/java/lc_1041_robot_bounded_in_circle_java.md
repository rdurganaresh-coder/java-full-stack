<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1041 — Robot Bounded In Circle

### *Bit Manipulation & Math · Math, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1041** | 🟡 Medium | Math, String, Simulation | [`Solution1041_RobotBoundedInCircle.java`](./Solution1041_RobotBoundedInCircle.java) | [Open Problem](https://leetcode.com/problems/robot-bounded-in-circle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On an infinite plane, a robot initially stands at `(0, 0)` and faces north. Note that:

  * The **north direction** is the positive direction of the y-axis.
  * The **south direction** is the negative direction of the y-axis.
  * The **east direction** is the positive direction of the x-axis.
  * The **west direction** is the negative direction of the x-axis.



The robot can receive one of three instructions:

  * `"G"`: go straight 1 unit.
  * `"L"`: turn 90 degrees to the left (i.e., anti-clockwise direction).
  * `"R"`: turn 90 degrees to the right (i.e., clockwise direction).



The robot performs the `instructions` given in order, and repeats them forever.

Return `true` if and only if there exists a circle in the plane such that the robot never leaves the circle.

**Example 1:**
    
    
    **Input:** instructions = "GGLLGG"
    **Output:** true
    **Explanation:** The robot is initially at (0, 0) facing the north direction.
    "G": move one step. Position: (0, 1). Direction: North.
    "G": move one step. Position: (0, 2). Direction: North.
    "L": turn 90 degrees anti-clockwise. Position: (0, 2). Direction: West.
    "L": turn 90 degrees anti-clockwise. Position: (0, 2). Direction: South.
    "G": move one step. Position: (0, 1). Direction: South.
    "G": move one step. Position: (0, 0). Direction: South.
    Repeating the instructions, the robot goes into the cycle: (0, 0) --> (0, 1) --> (0, 2) --> (0, 1) --> (0, 0).
    Based on that, we return true.
    

**Example 2:**
    
    
    **Input:** instructions = "GG"
    **Output:** false
    **Explanation:** The robot is initially at (0, 0) facing the north direction.
    "G": move one step. Position: (0, 1). Direction: North.
    "G": move one step. Position: (0, 2). Direction: North.
    Repeating the instructions, keeps advancing in the north direction and does not go into cycles.
    Based on that, we return false.
    

**Example 3:**
    
    
    **Input:** instructions = "GL"
    **Output:** true
    **Explanation:** The robot is initially at (0, 0) facing the north direction.
    "G": move one step. Position: (0, 1). Direction: North.
    "L": turn 90 degrees anti-clockwise. Position: (0, 1). Direction: West.
    "G": move one step. Position: (-1, 1). Direction: West.
    "L": turn 90 degrees anti-clockwise. Position: (-1, 1). Direction: South.
    "G": move one step. Position: (-1, 0). Direction: South.
    "L": turn 90 degrees anti-clockwise. Position: (-1, 0). Direction: East.
    "G": move one step. Position: (0, 0). Direction: East.
    "L": turn 90 degrees anti-clockwise. Position: (0, 0). Direction: North.
    Repeating the instructions, the robot goes into the cycle: (0, 0) --> (0, 1) --> (-1, 1) --> (-1, 0) --> (0, 0).
    Based on that, we return true.
    

**Constraints:**

  * `1 <= instructions.length <= 100`
  * `instructions[i]` is `'G'`, `'L'` or, `'R'`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1041_RobotBoundedInCircle.java`](./Solution1041_RobotBoundedInCircle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If, you are preperaing for `AMAZON interview` or will prepare. Then according to `LeetCode premium` it is no.1 most asked Question by **Amazon** as per now

*`So, Ladies n Gentlemen without any further due, let\'s start:`*
**Intution:**
The robot can face in at most four directions in the 2dimensional plane, such as "North", "South", "East", "West".

If the robot\'s position is bounded in a fix circular radius, the robot must eventually return to its starting position after a fixed number of instruction\'s.

**Approach Explained :**

So, suppose we have a **2 dimensional grid** we have. WIth an instruction of **"GGLLGG"**. which states **go-go | turn to left 90 degree-turn to left 90 degree | go-go**. If we gonna repeat forever, we will get **stuck in an infinite loop** for now..
1. Let\'s kind of simulate it 1st, we intially **start at the origin**. And let\'s have our direction facing **North** intially we are facing north, we gonna move **twice** and still facing **North** so, what happen is we move by 1, then move by 2 we gonna be in this position **still facing North.**
2. And then we **turn left twice**. So, if we turn left 1 90 degree we will be facing Left, if we do twice then we are **facing Down**.
3. Then, we **go-go.** Go, down 1 - Go down 2 and we start back at the **origin**. The only difference is now, **instead of facing North** we are **facing South**. But, obviously we get back to start.

`Let me show you in a diagram:`

**Now you can ask, can we go for an another loop**. Just as we did before? My answer is **YES**, this path is some kind of a **Vector** on this 2 dimensional grid. So, in the above case the **vector was Up by 2** & then went **staright down by 2**. So, in **total the vector was a net difference of "0"** So, basically it started where it\'s end.

Even though, **first we facing North**, now we **facing South**, it\'s gonna **follow that same path**. It\'s gonna move by 2 and go back in same direction it\'s came from. Because **this Vector is a "0" vector doesn\'t move any where**.

So, with this atleast yes, we gonna **return True**. Because this robot stuck in an infinite loop and we only end, if we see a **circlular path**

*Now, let\'s code it up:*
`Code each line explained : Similar for C++ & Java`
* Step1:

* Step2:

* Final Step:

**Complete Code :**

**Java**

C++

ANALYSIS :-
* **Time Complexity :-** BigO(N)

* **Space Complexity :-** BigO(1)

_Explanation source: [original post](https://leetcode.com/problems/robot-bounded-in-circle/solutions/1676710/)_

```java
import java.util.*;

public class Solution1041_RobotBoundedInCircle {
    public boolean isRobotBounded(String instructions) {
        int x=0, y=0; 
        int dirX = 0, dirY=1; 

        for(char ch : instructions.toCharArray()){
            if(ch == 'G'){
                x += dirX;
                y += dirY;
            } else if(ch == 'L'){ 
                int temp = dirX;
                dirX = -1*dirY;
                dirY = temp;
            } else{
                int temp = dirX;
                dirX = dirY;
                dirY = -1*temp;
            }
        }

        return (x==0 && y==0) || (dirX!=0 || dirY!=1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1041_RobotBoundedInCircleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1041_robot_bounded_in_circle/java/Solution1041_RobotBoundedInCircleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
