import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3083_existence_of_a_substring_in_a_string_and_its_reverse/python'))

import pytest

from Solution3083_ExistenceOfASubstringInAStringAndItsReverse import Solution3083_ExistenceOfASubstringInAStringAndItsReverse


def test_example1():
    assert Solution3083_ExistenceOfASubstringInAStringAndItsReverse().isSubstringPresent('leetcode') == True


def test_example2():
    assert Solution3083_ExistenceOfASubstringInAStringAndItsReverse().isSubstringPresent('abcba') == True


def test_example3():
    assert Solution3083_ExistenceOfASubstringInAStringAndItsReverse().isSubstringPresent('abcd') == False
