import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2917_find_the_k_or_of_an_array/python'))

import pytest

from Solution2917_FindTheKOrOfAnArray import Solution2917_FindTheKOrOfAnArray


def test_example1():
    assert Solution2917_FindTheKOrOfAnArray().findKOr([7, 12, 9, 8, 9, 15], 4) == 9


def test_example2():
    assert Solution2917_FindTheKOrOfAnArray().findKOr([2, 12, 1, 11, 4, 5], 6) == 0


def test_example3():
    assert Solution2917_FindTheKOrOfAnArray().findKOr([10, 8, 5, 9, 11, 6, 8], 1) == 15
