import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0219_contains_duplicate_ii/python'))

import pytest

from Solution0219_ContainsDuplicateIi_Approach1 import Solution0219_ContainsDuplicateIi_Approach1


def test_example1():
    assert Solution0219_ContainsDuplicateIi_Approach1().containsNearbyDuplicate([1, 2, 3, 1], 3) == True


def test_example2():
    assert Solution0219_ContainsDuplicateIi_Approach1().containsNearbyDuplicate([1, 0, 1, 1], 1) == True


def test_example3():
    assert Solution0219_ContainsDuplicateIi_Approach1().containsNearbyDuplicate([1, 2, 3, 1, 2, 3], 2) == False
