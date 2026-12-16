import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1625_lexicographically_smallest_string_after_applying_operations/python'))

import pytest

from Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1 import Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1


def test_example1():
    assert Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1().findLexSmallestString('5525', 9, 2) == '2050'


def test_example2():
    assert Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1().findLexSmallestString('74', 5, 1) == '24'


def test_example3():
    assert Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1().findLexSmallestString('0011', 4, 2) == '0011'
