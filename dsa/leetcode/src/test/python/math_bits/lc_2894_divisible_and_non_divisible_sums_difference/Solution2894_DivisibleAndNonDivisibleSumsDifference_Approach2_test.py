import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2894_divisible_and_non_divisible_sums_difference/python'))

import pytest

from Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2 import Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2


def test_example1():
    assert Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2().differenceOfSums(10, 3) == 19


def test_example2():
    assert Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2().differenceOfSums(5, 6) == 15


def test_example3():
    assert Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2().differenceOfSums(5, 1) == -15
