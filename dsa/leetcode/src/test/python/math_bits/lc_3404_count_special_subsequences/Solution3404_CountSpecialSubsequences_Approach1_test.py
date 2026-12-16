import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3404_count_special_subsequences/python'))

import pytest

from Solution3404_CountSpecialSubsequences_Approach1 import Solution3404_CountSpecialSubsequences_Approach1


def test_example1():
    assert Solution3404_CountSpecialSubsequences_Approach1().numberOfSubsequences([1, 2, 3, 4, 3, 6, 1]) == 1


def test_example2():
    assert Solution3404_CountSpecialSubsequences_Approach1().numberOfSubsequences([3, 4, 3, 4, 3, 4, 3, 4]) == 3
