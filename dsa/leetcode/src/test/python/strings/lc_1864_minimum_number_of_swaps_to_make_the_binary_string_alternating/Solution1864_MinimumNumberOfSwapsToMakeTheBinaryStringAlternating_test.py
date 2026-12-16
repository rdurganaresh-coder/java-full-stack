import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1864_minimum_number_of_swaps_to_make_the_binary_string_alternating/python'))

import pytest

from Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating import Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating


def test_example1():
    assert Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating().minSwaps('111000') == 1


def test_example2():
    assert Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating().minSwaps('010') == 0


def test_example3():
    assert Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating().minSwaps('1110') == -1
