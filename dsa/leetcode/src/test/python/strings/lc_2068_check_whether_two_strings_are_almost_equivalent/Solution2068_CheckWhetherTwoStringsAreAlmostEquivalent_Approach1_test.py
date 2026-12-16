import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2068_check_whether_two_strings_are_almost_equivalent/python'))

import pytest

from Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1 import Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1


def test_example1():
    assert Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1().checkAlmostEquivalent('aaaa', 'bccb') == False


def test_example2():
    assert Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1().checkAlmostEquivalent('abcdeef', 'abaaacc') == True


def test_example3():
    assert Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1().checkAlmostEquivalent('cccddabba', 'babababab') == True
