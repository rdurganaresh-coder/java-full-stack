import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0504_base_7/python'))

import pytest

from Solution0504_Base7_Approach1 import Solution0504_Base7_Approach1


def test_example1():
    assert Solution0504_Base7_Approach1().convertToBase7(100) == '202'


def test_example2():
    assert Solution0504_Base7_Approach1().convertToBase7(-7) == '-10'
