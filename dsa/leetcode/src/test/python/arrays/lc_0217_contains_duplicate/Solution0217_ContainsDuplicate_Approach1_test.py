import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0217_contains_duplicate/python'))

import pytest

from Solution0217_ContainsDuplicate_Approach1 import Solution0217_ContainsDuplicate_Approach1


def test_example1():
    assert Solution0217_ContainsDuplicate_Approach1().containsDuplicate([1, 2, 3, 1]) == True


def test_example2():
    assert Solution0217_ContainsDuplicate_Approach1().containsDuplicate([1, 2, 3, 4]) == False


def test_example3():
    assert Solution0217_ContainsDuplicate_Approach1().containsDuplicate([1, 1, 1, 3, 3, 4, 3, 2, 4, 2]) == True
