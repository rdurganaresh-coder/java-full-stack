import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0467_unique_substrings_in_wraparound_string/python'))

import pytest

from Solution0467_UniqueSubstringsInWraparoundString import Solution0467_UniqueSubstringsInWraparoundString


def test_example1():
    assert Solution0467_UniqueSubstringsInWraparoundString().findSubstringInWraproundString('a') == 1


def test_example2():
    assert Solution0467_UniqueSubstringsInWraparoundString().findSubstringInWraproundString('cac') == 2


def test_example3():
    assert Solution0467_UniqueSubstringsInWraparoundString().findSubstringInWraproundString('zab') == 6
