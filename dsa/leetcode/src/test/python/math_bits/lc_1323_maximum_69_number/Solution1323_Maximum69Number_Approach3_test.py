import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1323_maximum_69_number/python'))

import pytest

from Solution1323_Maximum69Number_Approach3 import Solution1323_Maximum69Number_Approach3


def test_example1():
    assert Solution1323_Maximum69Number_Approach3().maximum69Number(9669) == 9969


def test_example2():
    assert Solution1323_Maximum69Number_Approach3().maximum69Number(9996) == 9999


def test_example3():
    assert Solution1323_Maximum69Number_Approach3().maximum69Number(9999) == 9999
