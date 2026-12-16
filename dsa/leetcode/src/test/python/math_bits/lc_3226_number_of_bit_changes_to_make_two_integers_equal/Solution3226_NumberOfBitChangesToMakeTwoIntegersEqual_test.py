import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3226_number_of_bit_changes_to_make_two_integers_equal/python'))

import pytest

from Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual import Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual


def test_example1():
    assert Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual().minChanges(13, 4) == 2


def test_example2():
    assert Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual().minChanges(21, 21) == 0


def test_example3():
    assert Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual().minChanges(14, 13) == -1
