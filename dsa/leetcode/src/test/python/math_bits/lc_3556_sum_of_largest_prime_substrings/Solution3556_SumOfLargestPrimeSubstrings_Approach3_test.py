import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3556_sum_of_largest_prime_substrings/python'))

import pytest

from Solution3556_SumOfLargestPrimeSubstrings_Approach3 import Solution3556_SumOfLargestPrimeSubstrings_Approach3


def test_example1():
    assert Solution3556_SumOfLargestPrimeSubstrings_Approach3().sumOfLargestPrimes('12234') == 1469


def test_example2():
    assert Solution3556_SumOfLargestPrimeSubstrings_Approach3().sumOfLargestPrimes('111') == 11
