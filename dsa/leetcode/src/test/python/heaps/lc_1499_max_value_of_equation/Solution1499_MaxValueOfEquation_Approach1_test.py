import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1499_max_value_of_equation/python'))

import pytest

from Solution1499_MaxValueOfEquation_Approach1 import Solution1499_MaxValueOfEquation_Approach1


def test_example1():
    assert Solution1499_MaxValueOfEquation_Approach1().findMaxValueOfEquation([[1, 3], [2, 0], [5, 10], [6, -10]], 1) == 4


def test_example2():
    assert Solution1499_MaxValueOfEquation_Approach1().findMaxValueOfEquation([[0, 0], [3, 0], [9, 2]], 3) == 3
