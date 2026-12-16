import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1759_count_number_of_homogenous_substrings/python'))

import pytest

from Solution1759_CountNumberOfHomogenousSubstrings import Solution1759_CountNumberOfHomogenousSubstrings


def test_example1():
    assert Solution1759_CountNumberOfHomogenousSubstrings().countHomogenous('abbcccaa') == 13


def test_example2():
    assert Solution1759_CountNumberOfHomogenousSubstrings().countHomogenous('xy') == 2


def test_example3():
    assert Solution1759_CountNumberOfHomogenousSubstrings().countHomogenous('zzzzz') == 15
