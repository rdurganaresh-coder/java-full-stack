import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2864_maximum_odd_binary_number/python'))

import pytest

from Solution2864_MaximumOddBinaryNumber_Approach2 import Solution2864_MaximumOddBinaryNumber_Approach2


def test_example1():
    assert Solution2864_MaximumOddBinaryNumber_Approach2().maximumOddBinaryNumber('010') == '001'


def test_example2():
    assert Solution2864_MaximumOddBinaryNumber_Approach2().maximumOddBinaryNumber('0101') == '1001'
