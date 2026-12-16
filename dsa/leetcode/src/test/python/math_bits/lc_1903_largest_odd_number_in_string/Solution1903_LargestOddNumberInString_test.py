import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1903_largest_odd_number_in_string/python'))

import pytest

from Solution1903_LargestOddNumberInString import Solution1903_LargestOddNumberInString


def test_example1():
    assert Solution1903_LargestOddNumberInString().largestOddNumber('52') == '5'


def test_example2():
    assert Solution1903_LargestOddNumberInString().largestOddNumber('4206') == ''


def test_example3():
    assert Solution1903_LargestOddNumberInString().largestOddNumber('35427') == '35427'
