import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0066_plus_one/python'))

import pytest

from Solution0066_PlusOne_Approach1 import Solution0066_PlusOne_Approach1


def test_example1():
    assert Solution0066_PlusOne_Approach1().plusOne([1, 2, 3]) == [1, 2, 4]


def test_example2():
    assert Solution0066_PlusOne_Approach1().plusOne([4, 3, 2, 1]) == [4, 3, 2, 2]


def test_example3():
    assert Solution0066_PlusOne_Approach1().plusOne([9, 9, 9, 9]) == [1, 0, 0, 0, 0]


def test_example4():
    assert Solution0066_PlusOne_Approach1().plusOne([9]) == [1, 0]
