import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1513_number_of_substrings_with_only_1s/python'))

import pytest

from Solution1513_NumberOfSubstringsWithOnly1s_Approach2 import Solution1513_NumberOfSubstringsWithOnly1s_Approach2


def test_example1():
    assert Solution1513_NumberOfSubstringsWithOnly1s_Approach2().numSub('0110111') == 9


def test_example2():
    assert Solution1513_NumberOfSubstringsWithOnly1s_Approach2().numSub('101') == 2


def test_example3():
    assert Solution1513_NumberOfSubstringsWithOnly1s_Approach2().numSub('111111') == 21
