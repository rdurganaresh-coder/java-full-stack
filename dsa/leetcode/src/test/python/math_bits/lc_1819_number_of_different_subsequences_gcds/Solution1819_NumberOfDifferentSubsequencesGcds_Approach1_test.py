import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1819_number_of_different_subsequences_gcds/python'))

import pytest

from Solution1819_NumberOfDifferentSubsequencesGcds_Approach1 import Solution1819_NumberOfDifferentSubsequencesGcds_Approach1


def test_example1():
    assert Solution1819_NumberOfDifferentSubsequencesGcds_Approach1().countDifferentSubsequenceGCDs([6, 10, 3]) == 5


def test_example2():
    assert Solution1819_NumberOfDifferentSubsequencesGcds_Approach1().countDifferentSubsequenceGCDs([5, 15, 40, 5, 6]) == 7
