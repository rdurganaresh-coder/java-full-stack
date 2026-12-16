[← Back to topic](../../competitive_programming_README.md)

# Aks Primality Test (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/aks-primality-test/](https://www.geeksforgeeks.org/aks-primality-test/)

---

There are several primality test available to check whether the number is prime or not like [**Fermat's Theorem**](https://www.geeksforgeeks.org/dsa/fermat-method-of-primality-test/), [**Miller-Rabin**](https://www.geeksforgeeks.org/dsa/primality-test-set-3-miller-rabin/) Primality test and alot more. But problem with all of them is that they all are probabilistic in nature. So, here comes one another method i.e **AKS primality test (Agrawal–Kayal–Saxena primality test)** and it is **deterministically correct** for any general number.  
**Features of AKS primality test :**   
1\. The AKS algorithm can be used to verify the primality of any general number given.   
2\. The maximum running time of the algorithm can be expressed as a polynomial over the number of digits in the target number.   
3\. The algorithm is guaranteed to distinguish deterministically whether the target number is prime or composite.   
4\. The correctness of AKS is not conditional on any subsidiary unproven hypothesis.  
The AKS primality test is based upon the following theorem: An integer n greater than 2 is prime if and only if the polynomial congruence relation   
{\displaystyle (x+a)^{n}\equiv (x^{n}+a){\pmod {n}}}   
holds for some **a coprime to n**. Here x is just a formal symbol .  
The AKS test evaluates the equality by making complexity dependent on the size of r . This is expressed as   
{\displaystyle (x+a)^{n}\equiv (x^{n}+a){\pmod {x^{r}-1, n}}}   
which can be expressed in simpler term as   
{\displaystyle (x+a)^{n}-(x^{n}+a)=(x^{r}-1)g+nf}   
for some polynomials f and g .   
This congruence can be checked in polynomial time when r is polynomial to the digits of n. The AKS algorithm evaluates this congruence for a large set of a values, whose size is polynomial to the digits of n. The proof of validity of the AKS algorithm shows that one can find r and a set of a values with the above properties such that if the congruences hold then n is a power of a prime. The brute force approach would require the expansion of the **(x - a)^n** polynomial and a reduction (mod n) of the resulting n + 1 coefficients .  
As a should be co-prime to n. So, to implement this algorithm we can check by taking a = 1, but for large values of n we should take large values of a.   
 _**The algorithm is based on the condition**_**that if n is any number, then it is prime if,**  
**( x - 1 )^n - ( x^n - 1) is divisible by n.**  
Checking for n = 3 :  
(x-1)^3 - (x^3 - 1)   
= (x^3 - 3x^2 + 3x - 1) - (x^3 - 1)   
= -3x^2 + 3x  
As all the coefficients are divisible by n i.e. 3, so 3 (n) is prime. As the number increases, size increases.   
The code here is based on this condition and can check primes till 64 .  
Below is the implementation of above approach:   

**Output:**

**Time complexity:** O(n2)  
**Auxiliary space:** O(1) as space taken is constant.

  
**References:**   
<https://en.wikipedia.org/wiki/AKS_primality_test>   
<https://rosettacode.org/wiki/AKS_test_for_primes#C>   
<https://www.youtube.com/watch?v=HvMSRWTE2mI>

---

## Java Solutions

### Approach 1 — [`Solution2268_AksPrimalityTest.java`](./Solution2268_AksPrimalityTest.java)

```java
import java.util.*;
// Java code to check if number is prime. This
// program demonstrates concept behind AKS
// algorithm and doesn't implement the actual
// algorithm (This works only till n = 64)

public class Solution2268_AksPrimalityTest {
    // array used to store coefficients .
    static long c[] = new long[100];

    // function to calculate the coefficients
    // of (x - 1)^n - (x^n - 1) with the help
    // of Pascal's triangle .
    static void coef(int n)
    {
        c[0] = 1;
        for (int i = 0; i < n; c[0] = -c[0], i++) {
            c[1 + i] = 1;

            for (int j = i; j > 0; j--)
                c[j] = c[j - 1] - c[j];
        }
    }

    // function to check whether
    // the number is prime or not
    static boolean isPrime(int n)
    {
        // Calculating all the coefficients by
        // the function coef and storing all
        // the coefficients in c array .
        coef(n);

        // subtracting c[n] and adding c[0] by 1
        // as ( x - 1 )^n - ( x^n - 1), here we
        // are subtracting c[n] by 1 and adding
        // 1 in expression.
        c[0]++;
        c[n]--;

        // checking all the coefficients whether
        // they are divisible by n or not.
        // if n is not prime, then loop breaks
        // and (i > 0).
        int i = n;
        while ((i--) > 0 && c[i] % n == 0)
            ;

        // Return true if all coefficients are
        // divisible by n.
        return i < 0;
    }
    // Driver code
    public static void main(String[] args)
    {
        int n = 37;
        if (isPrime(n))
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
}

// This code is contributed by Anant Agarwal.
```

## Tests

- [`Solution2268_AksPrimalityTestTest.java`](../../../../../../test/java/gfg/competitive_programming/gfg_2268_aks_primality_test/java/Solution2268_AksPrimalityTestTest.java)
