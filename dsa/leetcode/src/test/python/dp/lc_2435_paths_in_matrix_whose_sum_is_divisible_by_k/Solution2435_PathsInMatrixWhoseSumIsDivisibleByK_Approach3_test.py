import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/python'))

import pytest

from Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3 import Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3


def test_example1():
    assert Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3().numberOfPaths([[5, 2, 4], [3, 0, 5], [0, 7, 2]], 3) == 2


def test_example2():
    assert Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3().numberOfPaths([[0, 0]], 5) == 1


def test_example3():
    assert Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3().numberOfPaths([[7, 3, 4, 9], [2, 3, 6, 2], [2, 3, 7, 0]], 1) == 10
