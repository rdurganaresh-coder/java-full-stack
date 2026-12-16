import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1955_count_number_of_special_subsequences/python'))

import pytest

from Solution1955_CountNumberOfSpecialSubsequences_Approach3 import Solution1955_CountNumberOfSpecialSubsequences_Approach3


def test_example1():
    assert Solution1955_CountNumberOfSpecialSubsequences_Approach3().countSpecialSubsequences([0, 1, 2, 2]) == 3


def test_example2():
    assert Solution1955_CountNumberOfSpecialSubsequences_Approach3().countSpecialSubsequences([2, 2, 0, 0]) == 0


def test_example3():
    assert Solution1955_CountNumberOfSpecialSubsequences_Approach3().countSpecialSubsequences([0, 1, 2, 0, 1, 2]) == 7
