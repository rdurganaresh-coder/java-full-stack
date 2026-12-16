import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1328_break_a_palindrome/python'))

import pytest

from Solution1328_BreakAPalindrome import Solution1328_BreakAPalindrome


def test_example1():
    assert Solution1328_BreakAPalindrome().breakPalindrome('abccba') == 'aaccba'


def test_example2():
    assert Solution1328_BreakAPalindrome().breakPalindrome('a') == ''
