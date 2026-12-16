import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1835_find_xor_sum_of_all_pairs_bitwise_and/python'))

import pytest

from Solution1835_FindXorSumOfAllPairsBitwiseAnd import Solution1835_FindXorSumOfAllPairsBitwiseAnd


def test_example1():
    assert Solution1835_FindXorSumOfAllPairsBitwiseAnd().getXORSum([1, 2, 3], [6, 5]) == 0


def test_example2():
    assert Solution1835_FindXorSumOfAllPairsBitwiseAnd().getXORSum([12], [4]) == 4
