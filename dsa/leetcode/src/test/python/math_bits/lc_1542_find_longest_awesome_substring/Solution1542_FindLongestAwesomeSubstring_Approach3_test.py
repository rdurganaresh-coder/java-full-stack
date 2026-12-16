import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1542_find_longest_awesome_substring/python'))

import pytest

from Solution1542_FindLongestAwesomeSubstring_Approach3 import Solution1542_FindLongestAwesomeSubstring_Approach3


def test_example1():
    assert Solution1542_FindLongestAwesomeSubstring_Approach3().longestAwesome('3242415') == 5


def test_example2():
    assert Solution1542_FindLongestAwesomeSubstring_Approach3().longestAwesome('12345678') == 1


def test_example3():
    assert Solution1542_FindLongestAwesomeSubstring_Approach3().longestAwesome('213123') == 6
