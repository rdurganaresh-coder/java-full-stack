import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2397_maximum_rows_covered_by_columns/python'))

import pytest

from Solution2397_MaximumRowsCoveredByColumns import Solution2397_MaximumRowsCoveredByColumns


def test_example1():
    assert Solution2397_MaximumRowsCoveredByColumns().maximumRows([[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 0, 1]], 2) == 3


def test_example2():
    assert Solution2397_MaximumRowsCoveredByColumns().maximumRows([[1], [0]], 1) == 2
