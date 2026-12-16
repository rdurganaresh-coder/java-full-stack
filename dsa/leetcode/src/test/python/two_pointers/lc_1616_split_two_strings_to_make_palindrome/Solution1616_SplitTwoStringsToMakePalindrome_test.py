import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1616_split_two_strings_to_make_palindrome/python'))

import pytest

from Solution1616_SplitTwoStringsToMakePalindrome import Solution1616_SplitTwoStringsToMakePalindrome


def test_example1():
    assert Solution1616_SplitTwoStringsToMakePalindrome().checkPalindromeFormation('x', 'y') == True


def test_example2():
    assert Solution1616_SplitTwoStringsToMakePalindrome().checkPalindromeFormation('xbdef', 'xecab') == False


def test_example3():
    assert Solution1616_SplitTwoStringsToMakePalindrome().checkPalindromeFormation('ulacfd', 'jizalu') == True
