import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0263_ugly_number/python'))

import pytest

from Solution0263_UglyNumber_Approach1 import Solution0263_UglyNumber_Approach1


def test_example1():
    assert Solution0263_UglyNumber_Approach1().isUgly(6) == True


def test_example2():
    assert Solution0263_UglyNumber_Approach1().isUgly(1) == True


def test_example3():
    assert Solution0263_UglyNumber_Approach1().isUgly(14) == False
