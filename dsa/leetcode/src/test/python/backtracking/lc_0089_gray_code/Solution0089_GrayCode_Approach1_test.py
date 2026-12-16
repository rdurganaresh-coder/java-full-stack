import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0089_gray_code/python'))

import pytest

from Solution0089_GrayCode_Approach1 import Solution0089_GrayCode_Approach1


def test_example1():
    assert Solution0089_GrayCode_Approach1().grayCode(2) == [0, 1, 3, 2]


def test_example2():
    assert Solution0089_GrayCode_Approach1().grayCode(1) == [0, 1]
