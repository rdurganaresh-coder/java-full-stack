import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1830_minimum_number_of_operations_to_make_string_sorted/python'))

import pytest

from Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2 import Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2


def test_example1():
    assert Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2().makeStringSorted('cba') == 5


def test_example2():
    assert Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2().makeStringSorted('aabaa') == 2
