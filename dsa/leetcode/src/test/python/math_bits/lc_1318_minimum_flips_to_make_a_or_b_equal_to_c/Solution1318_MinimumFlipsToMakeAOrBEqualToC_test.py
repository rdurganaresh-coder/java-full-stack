import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1318_minimum_flips_to_make_a_or_b_equal_to_c/python'))

import pytest

from Solution1318_MinimumFlipsToMakeAOrBEqualToC import Solution1318_MinimumFlipsToMakeAOrBEqualToC


def test_example1():
    assert Solution1318_MinimumFlipsToMakeAOrBEqualToC().minFlips(2, 6, 5) == 3


def test_example2():
    assert Solution1318_MinimumFlipsToMakeAOrBEqualToC().minFlips(4, 2, 7) == 1


def test_example3():
    assert Solution1318_MinimumFlipsToMakeAOrBEqualToC().minFlips(1, 2, 3) == 0
