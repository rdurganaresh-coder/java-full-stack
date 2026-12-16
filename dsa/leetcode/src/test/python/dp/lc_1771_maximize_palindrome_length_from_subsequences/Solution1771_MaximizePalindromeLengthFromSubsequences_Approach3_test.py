import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1771_maximize_palindrome_length_from_subsequences/python'))

import pytest

from Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3 import Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3


def test_example1():
    assert Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3().longestPalindrome('cacb', 'cbba') == 5


def test_example2():
    assert Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3().longestPalindrome('ab', 'ab') == 3


def test_example3():
    assert Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3().longestPalindrome('aa', 'bb') == 0
