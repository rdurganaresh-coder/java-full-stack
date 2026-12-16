import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1814_count_nice_pairs_in_an_array/python'))

import pytest

from Solution1814_CountNicePairsInAnArray import Solution1814_CountNicePairsInAnArray


def test_example1():
    assert Solution1814_CountNicePairsInAnArray().countNicePairs([42, 11, 1, 97]) == 2


def test_example2():
    assert Solution1814_CountNicePairsInAnArray().countNicePairs([13, 10, 35, 24, 76]) == 4
