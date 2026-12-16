import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2536_increment_submatrices_by_one/python'))

import pytest

from Solution2536_IncrementSubmatricesByOne_Approach3 import Solution2536_IncrementSubmatricesByOne_Approach3


def test_example1():
    assert Solution2536_IncrementSubmatricesByOne_Approach3().rangeAddQueries(3, [[1, 1, 2, 2], [0, 0, 1, 1]]) == [[1, 1, 0], [1, 2, 1], [0, 1, 1]]


def test_example2():
    assert Solution2536_IncrementSubmatricesByOne_Approach3().rangeAddQueries(2, [[0, 0, 1, 1]]) == [[1, 1], [1, 1]]
