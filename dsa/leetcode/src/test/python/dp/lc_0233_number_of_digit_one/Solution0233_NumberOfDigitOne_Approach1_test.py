import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0233_number_of_digit_one/python'))

import pytest

from Solution0233_NumberOfDigitOne_Approach1 import Solution0233_NumberOfDigitOne_Approach1


def test_example1():
    assert Solution0233_NumberOfDigitOne_Approach1().countDigitOne(13) == 6


def test_example2():
    assert Solution0233_NumberOfDigitOne_Approach1().countDigitOne(0) == 0
