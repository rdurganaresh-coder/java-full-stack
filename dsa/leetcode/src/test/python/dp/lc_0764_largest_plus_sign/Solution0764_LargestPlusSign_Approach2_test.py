import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0764_largest_plus_sign/python'))

import pytest

from Solution0764_LargestPlusSign_Approach2 import Solution0764_LargestPlusSign_Approach2


def test_example1():
    assert Solution0764_LargestPlusSign_Approach2().orderOfLargestPlusSign(5, [[4, 2]]) == 2


def test_example2():
    assert Solution0764_LargestPlusSign_Approach2().orderOfLargestPlusSign(1, [[0, 0]]) == 0
