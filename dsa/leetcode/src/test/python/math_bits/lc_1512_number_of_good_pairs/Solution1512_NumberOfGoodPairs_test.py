import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1512_number_of_good_pairs/python'))

import pytest

from Solution1512_NumberOfGoodPairs import Solution1512_NumberOfGoodPairs


def test_example1():
    assert Solution1512_NumberOfGoodPairs().numIdenticalPairs([1, 2, 3, 1, 1, 3]) == 4


def test_example2():
    assert Solution1512_NumberOfGoodPairs().numIdenticalPairs([1, 1, 1, 1]) == 6


def test_example3():
    assert Solution1512_NumberOfGoodPairs().numIdenticalPairs([1, 2, 3]) == 0
