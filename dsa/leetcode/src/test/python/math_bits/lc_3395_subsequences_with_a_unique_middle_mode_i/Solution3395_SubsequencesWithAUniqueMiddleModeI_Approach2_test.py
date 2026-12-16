import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/python'))

import pytest

from Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2 import Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2


def test_example1():
    assert Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2().subsequencesWithMiddleMode([1, 1, 1, 1, 1, 1]) == 6


def test_example2():
    assert Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2().subsequencesWithMiddleMode([1, 2, 2, 3, 3, 4]) == 4


def test_example3():
    assert Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2().subsequencesWithMiddleMode([0, 1, 2, 3, 4, 5, 6, 7, 8]) == 0
