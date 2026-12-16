import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0043_multiply_strings/python'))

import pytest

from Solution0043_MultiplyStrings_Approach1 import Solution0043_MultiplyStrings_Approach1


def test_example1():
    assert Solution0043_MultiplyStrings_Approach1().multiply('2', '3') == '6'


def test_example2():
    assert Solution0043_MultiplyStrings_Approach1().multiply('123', '456') == '56088'
