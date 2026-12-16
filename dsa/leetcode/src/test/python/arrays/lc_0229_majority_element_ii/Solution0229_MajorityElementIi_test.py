import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0229_majority_element_ii/python'))

import pytest

from Solution0229_MajorityElementIi import Solution0229_MajorityElementIi


def test_example1():
    assert Solution0229_MajorityElementIi().majorityElement([3, 2, 3]) == [3]


def test_example2():
    assert Solution0229_MajorityElementIi().majorityElement([1]) == [1]


def test_example3():
    assert Solution0229_MajorityElementIi().majorityElement([1, 2]) == [1, 2]
