import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2523_closest_prime_numbers_in_range/python'))

import pytest

from Solution2523_ClosestPrimeNumbersInRange_Approach1 import Solution2523_ClosestPrimeNumbersInRange_Approach1


def test_example1():
    assert Solution2523_ClosestPrimeNumbersInRange_Approach1().closestPrimes(10, 19) == [11, 13]


def test_example2():
    assert Solution2523_ClosestPrimeNumbersInRange_Approach1().closestPrimes(4, 6) == [-1, -1]
