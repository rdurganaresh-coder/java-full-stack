import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0992_subarrays_with_k_different_integers/python'))

import pytest

from Solution0992_SubarraysWithKDifferentIntegers_Approach1 import Solution0992_SubarraysWithKDifferentIntegers_Approach1


def test_example1():
    assert Solution0992_SubarraysWithKDifferentIntegers_Approach1().subarraysWithKDistinct([1, 2, 1, 2, 3], 2) == 7


def test_example2():
    assert Solution0992_SubarraysWithKDifferentIntegers_Approach1().subarraysWithKDistinct([1, 2, 1, 3, 4], 3) == 3
