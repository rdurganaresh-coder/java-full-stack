import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2249_count_lattice_points_inside_a_circle/python'))

import pytest

from Solution2249_CountLatticePointsInsideACircle_Approach1 import Solution2249_CountLatticePointsInsideACircle_Approach1


def test_example1():
    assert Solution2249_CountLatticePointsInsideACircle_Approach1().countLatticePoints([[2, 2, 1]]) == 5


def test_example2():
    assert Solution2249_CountLatticePointsInsideACircle_Approach1().countLatticePoints([[2, 2, 2], [3, 4, 1]]) == 16
