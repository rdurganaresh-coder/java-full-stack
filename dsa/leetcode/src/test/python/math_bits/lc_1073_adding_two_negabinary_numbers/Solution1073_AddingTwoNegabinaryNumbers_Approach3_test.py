import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1073_adding_two_negabinary_numbers/python'))

import pytest

from Solution1073_AddingTwoNegabinaryNumbers_Approach3 import Solution1073_AddingTwoNegabinaryNumbers_Approach3


def test_example1():
    assert Solution1073_AddingTwoNegabinaryNumbers_Approach3().addNegabinary([1, 1, 1, 1, 1], [1, 0, 1]) == [1, 0, 0, 0, 0]


def test_example2():
    assert Solution1073_AddingTwoNegabinaryNumbers_Approach3().addNegabinary([0], [0]) == [0]


def test_example3():
    assert Solution1073_AddingTwoNegabinaryNumbers_Approach3().addNegabinary([0], [1]) == [1]
