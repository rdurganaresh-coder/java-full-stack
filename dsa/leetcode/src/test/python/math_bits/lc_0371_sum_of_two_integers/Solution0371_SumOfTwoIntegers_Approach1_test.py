import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0371_sum_of_two_integers/python'))

import pytest

from Solution0371_SumOfTwoIntegers_Approach1 import Solution0371_SumOfTwoIntegers_Approach1


def test_example1():
    assert Solution0371_SumOfTwoIntegers_Approach1().getSum(1, 2) == 3


def test_example2():
    assert Solution0371_SumOfTwoIntegers_Approach1().getSum(2, 3) == 5
