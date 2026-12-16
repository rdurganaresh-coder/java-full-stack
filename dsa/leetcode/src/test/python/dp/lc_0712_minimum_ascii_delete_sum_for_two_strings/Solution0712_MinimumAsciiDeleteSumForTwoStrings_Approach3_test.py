import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/python'))

import pytest

from Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3 import Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3


def test_example1():
    assert Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3().minimumDeleteSum('sea', 'eat') == 231


def test_example2():
    assert Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3().minimumDeleteSum('delete', 'leet') == 403
