import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1967_number_of_strings_that_appear_as_substrings_in_word/python'))

import pytest

from Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3 import Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3


def test_example1():
    assert Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3().numOfStrings(['a', 'abc', 'bc', 'd'], 'abc') == 3


def test_example2():
    assert Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3().numOfStrings(['a', 'b', 'c'], 'aaaaabbbbb') == 2


def test_example3():
    assert Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3().numOfStrings(['a', 'a', 'a'], 'ab') == 3
