import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0989_add_to_array_form_of_integer/python'))

import pytest

from Solution0989_AddToArrayFormOfInteger import Solution0989_AddToArrayFormOfInteger


def test_example1():
    assert Solution0989_AddToArrayFormOfInteger().addToArrayForm([1, 2, 0, 0], 34) == [1, 2, 3, 4]


def test_example2():
    assert Solution0989_AddToArrayFormOfInteger().addToArrayForm([2, 7, 4], 181) == [4, 5, 5]


def test_example3():
    assert Solution0989_AddToArrayFormOfInteger().addToArrayForm([2, 1, 5], 806) == [1, 0, 2, 1]
