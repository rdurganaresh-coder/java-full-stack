import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2392_build_a_matrix_with_conditions/python'))

import pytest

from Solution2392_BuildAMatrixWithConditions_Approach1 import Solution2392_BuildAMatrixWithConditions_Approach1


def test_example1():
    assert Solution2392_BuildAMatrixWithConditions_Approach1().buildMatrix(3, [[1, 2], [3, 2]], [[2, 1], [3, 2]]) == [[3, 0, 0], [0, 0, 1], [0, 2, 0]]


def test_example2():
    assert Solution2392_BuildAMatrixWithConditions_Approach1().buildMatrix(3, [[1, 2], [2, 3], [3, 1], [2, 3]], [[2, 1]]) == []
