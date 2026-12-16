import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/python'))

import pytest

from Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2 import Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2


def test_example1():
    assert Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2().areAlmostEqual('bank', 'kanb') == True


def test_example2():
    assert Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2().areAlmostEqual('attack', 'defend') == False


def test_example3():
    assert Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2().areAlmostEqual('kelb', 'kelb') == True
