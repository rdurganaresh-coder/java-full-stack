import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0125_valid_palindrome/python'))

import pytest

from Solution0125_ValidPalindrome_Approach1 import Solution0125_ValidPalindrome_Approach1


def test_example1():
    assert Solution0125_ValidPalindrome_Approach1().isPalindrome('A man, a plan, a canal: Panama') == True


def test_example2():
    assert Solution0125_ValidPalindrome_Approach1().isPalindrome('race a car') == False


def test_example3():
    assert Solution0125_ValidPalindrome_Approach1().isPalindrome(' ') == True
