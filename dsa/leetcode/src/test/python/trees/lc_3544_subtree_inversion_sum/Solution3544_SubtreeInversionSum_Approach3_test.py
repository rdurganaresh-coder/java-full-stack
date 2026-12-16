import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3544_subtree_inversion_sum/python'))

import pytest

from Solution3544_SubtreeInversionSum_Approach3 import Solution3544_SubtreeInversionSum_Approach3


def test_example1():
    assert Solution3544_SubtreeInversionSum_Approach3().subtreeInversionSum([[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [2, 6]], [4, -8, -6, 3, 7, -2, 5], 2) == 27


def test_example2():
    assert Solution3544_SubtreeInversionSum_Approach3().subtreeInversionSum([[0, 1], [1, 2], [2, 3], [3, 4]], [-1, 3, -2, 4, -5], 2) == 9


def test_example3():
    assert Solution3544_SubtreeInversionSum_Approach3().subtreeInversionSum([[0, 1], [0, 2]], [0, -1, -2], 3) == 3
