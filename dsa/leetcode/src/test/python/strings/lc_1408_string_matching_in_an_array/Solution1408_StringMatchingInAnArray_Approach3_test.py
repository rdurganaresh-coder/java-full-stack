import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1408_string_matching_in_an_array/python'))

import pytest

from Solution1408_StringMatchingInAnArray_Approach3 import Solution1408_StringMatchingInAnArray_Approach3


def test_example1():
    assert sorted(map(repr, Solution1408_StringMatchingInAnArray_Approach3().stringMatching(['mass', 'as', 'hero', 'superhero']))) == sorted(map(repr, ['as', 'hero']))


def test_example2():
    assert sorted(map(repr, Solution1408_StringMatchingInAnArray_Approach3().stringMatching(['leetcode', 'et', 'code']))) == sorted(map(repr, ['et', 'code']))


def test_example3():
    assert sorted(map(repr, Solution1408_StringMatchingInAnArray_Approach3().stringMatching(['blue', 'green', 'bu']))) == sorted(map(repr, []))
