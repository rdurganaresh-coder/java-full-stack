import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/python'))

import pytest

from Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1 import Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1


def test_example1():
    assert Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1().findValidPair('2523533') == '23'


def test_example2():
    assert Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1().findValidPair('221') == '21'


def test_example3():
    assert Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1().findValidPair('22') == ''
