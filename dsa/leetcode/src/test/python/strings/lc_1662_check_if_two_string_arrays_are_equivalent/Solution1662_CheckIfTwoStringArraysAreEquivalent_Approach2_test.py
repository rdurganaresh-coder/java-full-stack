import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1662_check_if_two_string_arrays_are_equivalent/python'))

import pytest

from Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2 import Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2


def test_example1():
    assert Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2().arrayStringsAreEqual(['ab', 'c'], ['a', 'bc']) == True


def test_example2():
    assert Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2().arrayStringsAreEqual(['a', 'cb'], ['ab', 'c']) == False


def test_example3():
    assert Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2().arrayStringsAreEqual(['abc', 'd', 'defg'], ['abcddefg']) == True
