import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1400_construct_k_palindrome_strings/python'))

import pytest

from Solution1400_ConstructKPalindromeStrings_Approach1 import Solution1400_ConstructKPalindromeStrings_Approach1


def test_example1():
    assert Solution1400_ConstructKPalindromeStrings_Approach1().canConstruct('annabelle', 2) == True


def test_example2():
    assert Solution1400_ConstructKPalindromeStrings_Approach1().canConstruct('leetcode', 3) == False


def test_example3():
    assert Solution1400_ConstructKPalindromeStrings_Approach1().canConstruct('true', 4) == True
