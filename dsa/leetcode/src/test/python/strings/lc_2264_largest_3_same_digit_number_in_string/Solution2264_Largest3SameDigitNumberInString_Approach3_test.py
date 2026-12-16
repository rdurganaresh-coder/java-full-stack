import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2264_largest_3_same_digit_number_in_string/python'))

import pytest

from Solution2264_Largest3SameDigitNumberInString_Approach3 import Solution2264_Largest3SameDigitNumberInString_Approach3


def test_example1():
    assert Solution2264_Largest3SameDigitNumberInString_Approach3().largestGoodInteger('6777133339') == '777'


def test_example2():
    assert Solution2264_Largest3SameDigitNumberInString_Approach3().largestGoodInteger('2300019') == '000'


def test_example3():
    assert Solution2264_Largest3SameDigitNumberInString_Approach3().largestGoodInteger('42352338') == ''
