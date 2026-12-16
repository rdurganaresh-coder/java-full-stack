import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0264_ugly_number_ii/python'))

import pytest

from Solution0264_UglyNumberIi_Approach2 import Solution0264_UglyNumberIi_Approach2


def test_example1():
    assert Solution0264_UglyNumberIi_Approach2().nthUglyNumber(10) == 12


def test_example2():
    assert Solution0264_UglyNumberIi_Approach2().nthUglyNumber(1) == 1
