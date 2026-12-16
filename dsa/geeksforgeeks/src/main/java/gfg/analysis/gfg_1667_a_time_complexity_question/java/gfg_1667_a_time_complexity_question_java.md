[← Back to topic](../../analysis_README.md)

# A Time Complexity Question (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-time-complexity-question/](https://www.geeksforgeeks.org/a-time-complexity-question/)

---

What is the time complexity of following function fun()? Assume that log(x) returns log value in base 2. 

Time Complexity of the above function can be written as ?(log 1) + ?(log 2) + ?(log 3) + . . . . + ?(log n) which is ?(log n!)  
Order of growth of 'log n!' and 'n log n' is same for large values of n, i.e., ?(log n!) = ?(n log n). So time complexity of fun() is ?(n log n).  
The expression ?(log n!) = ?(n log n) can be easily derived from following [Stirling's approximation (or Stirling's formula)](https://en.wikipedia.org/wiki/Stirling%27s_approximation). 

  
Sources:   
<https://en.wikipedia.org/wiki/Stirling%27s_approximation>

---

## Java Solutions

### Approach 1 — [`Solution1667_ATimeComplexityQuestion.java`](./Solution1667_ATimeComplexityQuestion.java)

```java
import java.util.*;
public class Solution1667_ATimeComplexityQuestion {

    void fun()

    {

        int i, j;

        for (i = 1; i <= n; i++)

            for (j = 1; j <= log(i); j++)

                printf("GeeksforGeeks");

    }

    void fun()

    {

        int i, j;

        for (i = 1; i <= n; i++)

            for (j = 1; j <= log(i); j++)

                printf("GeeksforGeeks");

    }

    static void fun()

    {

        int i, j;

        for (i = 1; i <= n; i++)

            for (j = 1; j <= log(i); j++)

                System.out.printf("GeeksforGeeks");

    }

    

    // This code is contributed by umadevi9616

    static void fun()

    {

        int i, j;

        for (i = 1; i <= n; i++)

            for (j = 1; j <= log(i); j++)

                System.out.printf("GeeksforGeeks");

    }

    

    // This code is contributed by umadevi9616
}
```

## Tests

- [`Solution1667_ATimeComplexityQuestionTest.java`](../../../../../../test/java/gfg/analysis/gfg_1667_a_time_complexity_question/java/Solution1667_ATimeComplexityQuestionTest.java)
