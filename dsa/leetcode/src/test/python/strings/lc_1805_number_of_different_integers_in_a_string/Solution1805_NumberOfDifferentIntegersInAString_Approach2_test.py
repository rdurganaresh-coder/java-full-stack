import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1805_number_of_different_integers_in_a_string/python'))

import pytest

from Solution1805_NumberOfDifferentIntegersInAString_Approach2 import Solution1805_NumberOfDifferentIntegersInAString_Approach2


def test_example1():
    assert Solution1805_NumberOfDifferentIntegersInAString_Approach2().numDifferentIntegers('a123bc34d8ef34') == 3


def test_example2():
    assert Solution1805_NumberOfDifferentIntegersInAString_Approach2().numDifferentIntegers('leet1234code234') == 2


def test_example3():
    assert Solution1805_NumberOfDifferentIntegersInAString_Approach2().numDifferentIntegers('a1b01c001') == 1
