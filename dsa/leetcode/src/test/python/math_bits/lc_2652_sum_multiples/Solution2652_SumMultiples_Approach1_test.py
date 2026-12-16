import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2652_sum_multiples/python'))

import pytest

from Solution2652_SumMultiples_Approach1 import Solution2652_SumMultiples_Approach1


def test_example1():
    assert Solution2652_SumMultiples_Approach1().sumOfMultiples(7) == 21


def test_example2():
    assert Solution2652_SumMultiples_Approach1().sumOfMultiples(10) == 40


def test_example3():
    assert Solution2652_SumMultiples_Approach1().sumOfMultiples(9) == 30
