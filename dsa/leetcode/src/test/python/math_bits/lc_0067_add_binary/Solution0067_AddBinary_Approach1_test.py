import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0067_add_binary/python'))

import pytest

from Solution0067_AddBinary_Approach1 import Solution0067_AddBinary_Approach1


def test_example1():
    assert Solution0067_AddBinary_Approach1().addBinary('11', '1') == '100'


def test_example2():
    assert Solution0067_AddBinary_Approach1().addBinary('1010', '1011') == '10101'
