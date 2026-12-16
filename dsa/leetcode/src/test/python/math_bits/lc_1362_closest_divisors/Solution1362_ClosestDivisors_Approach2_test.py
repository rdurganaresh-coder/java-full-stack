import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1362_closest_divisors/python'))

import pytest

from Solution1362_ClosestDivisors_Approach2 import Solution1362_ClosestDivisors_Approach2


def test_example1():
    assert sorted(map(repr, Solution1362_ClosestDivisors_Approach2().closestDivisors(8))) == sorted(map(repr, [3, 3]))


def test_example2():
    assert sorted(map(repr, Solution1362_ClosestDivisors_Approach2().closestDivisors(123))) == sorted(map(repr, [5, 25]))


def test_example3():
    assert sorted(map(repr, Solution1362_ClosestDivisors_Approach2().closestDivisors(999))) == sorted(map(repr, [40, 25]))
