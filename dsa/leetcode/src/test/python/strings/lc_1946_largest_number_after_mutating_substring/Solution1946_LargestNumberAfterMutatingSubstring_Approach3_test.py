import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1946_largest_number_after_mutating_substring/python'))

import pytest

from Solution1946_LargestNumberAfterMutatingSubstring_Approach3 import Solution1946_LargestNumberAfterMutatingSubstring_Approach3


def test_example1():
    assert Solution1946_LargestNumberAfterMutatingSubstring_Approach3().maximumNumber('132', [9, 8, 5, 0, 3, 6, 4, 2, 6, 8]) == '832'


def test_example2():
    assert Solution1946_LargestNumberAfterMutatingSubstring_Approach3().maximumNumber('021', [9, 4, 3, 5, 7, 2, 1, 9, 0, 6]) == '934'


def test_example3():
    assert Solution1946_LargestNumberAfterMutatingSubstring_Approach3().maximumNumber('5', [1, 4, 7, 5, 3, 2, 5, 6, 9, 4]) == '5'
