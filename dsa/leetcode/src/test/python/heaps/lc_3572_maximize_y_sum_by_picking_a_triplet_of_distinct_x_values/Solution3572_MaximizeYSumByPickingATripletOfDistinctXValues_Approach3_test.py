import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/python'))

import pytest

from Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3 import Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3


def test_example1():
    assert Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3().maxSumDistinctTriplet([1, 2, 1, 3, 2], [5, 3, 4, 6, 2]) == 14


def test_example2():
    assert Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3().maxSumDistinctTriplet([1, 2, 1, 2], [4, 5, 6, 7]) == -1
