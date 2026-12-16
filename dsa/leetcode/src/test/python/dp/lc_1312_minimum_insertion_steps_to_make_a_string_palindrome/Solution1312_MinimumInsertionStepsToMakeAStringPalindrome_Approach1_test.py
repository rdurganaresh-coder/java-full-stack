import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/python'))

import pytest

from Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1 import Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1


def test_example1():
    assert Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1().minInsertions('zzazz') == 0


def test_example2():
    assert Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1().minInsertions('mbadm') == 2


def test_example3():
    assert Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1().minInsertions('leetcode') == 5
