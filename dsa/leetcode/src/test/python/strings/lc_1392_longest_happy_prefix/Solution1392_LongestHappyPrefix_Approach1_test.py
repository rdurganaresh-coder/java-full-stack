import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1392_longest_happy_prefix/python'))

import pytest

from Solution1392_LongestHappyPrefix_Approach1 import Solution1392_LongestHappyPrefix_Approach1


def test_example1():
    assert Solution1392_LongestHappyPrefix_Approach1().longestPrefix('level') == 'l'


def test_example2():
    assert Solution1392_LongestHappyPrefix_Approach1().longestPrefix('ababab') == 'abab'
