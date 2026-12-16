import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0738_monotone_increasing_digits/python'))

import pytest

from Solution0738_MonotoneIncreasingDigits_Approach2 import Solution0738_MonotoneIncreasingDigits_Approach2


def test_example1():
    assert Solution0738_MonotoneIncreasingDigits_Approach2().monotoneIncreasingDigits(10) == 9


def test_example2():
    assert Solution0738_MonotoneIncreasingDigits_Approach2().monotoneIncreasingDigits(1234) == 1234


def test_example3():
    assert Solution0738_MonotoneIncreasingDigits_Approach2().monotoneIncreasingDigits(332) == 299
