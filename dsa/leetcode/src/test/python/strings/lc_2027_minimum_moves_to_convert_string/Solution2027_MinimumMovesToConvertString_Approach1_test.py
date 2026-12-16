import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2027_minimum_moves_to_convert_string/python'))

import pytest

from Solution2027_MinimumMovesToConvertString_Approach1 import Solution2027_MinimumMovesToConvertString_Approach1


def test_example1():
    assert Solution2027_MinimumMovesToConvertString_Approach1().minimumMoves('XXX') == 1


def test_example2():
    assert Solution2027_MinimumMovesToConvertString_Approach1().minimumMoves('XXOX') == 2


def test_example3():
    assert Solution2027_MinimumMovesToConvertString_Approach1().minimumMoves('OOOO') == 0
