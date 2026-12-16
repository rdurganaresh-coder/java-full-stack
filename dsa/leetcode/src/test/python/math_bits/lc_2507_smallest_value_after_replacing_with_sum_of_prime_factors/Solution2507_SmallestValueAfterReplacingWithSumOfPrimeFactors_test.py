import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2507_smallest_value_after_replacing_with_sum_of_prime_factors/python'))

import pytest

from Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors import Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors


def test_example1():
    assert Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors().smallestValue(15) == 5


def test_example2():
    assert Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors().smallestValue(3) == 3
