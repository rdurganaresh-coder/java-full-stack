import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/python'))

import pytest

from Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1 import Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1


def test_example1():
    assert Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1().minInteger('4321', 4) == '1342'


def test_example2():
    assert Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1().minInteger('100', 1) == '010'


def test_example3():
    assert Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1().minInteger('36789', 1000) == '36789'
