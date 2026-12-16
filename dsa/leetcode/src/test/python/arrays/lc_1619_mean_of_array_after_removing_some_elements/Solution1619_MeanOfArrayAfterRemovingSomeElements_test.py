import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1619_mean_of_array_after_removing_some_elements/python'))

import pytest

from Solution1619_MeanOfArrayAfterRemovingSomeElements import Solution1619_MeanOfArrayAfterRemovingSomeElements


def test_example1():
    assert Solution1619_MeanOfArrayAfterRemovingSomeElements().trimMean([1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3]) == pytest.approx(2.0, abs=1e-5)


def test_example2():
    assert Solution1619_MeanOfArrayAfterRemovingSomeElements().trimMean([6, 2, 7, 5, 1, 2, 0, 3, 10, 2, 5, 0, 5, 5, 0, 8, 7, 6, 8, 0]) == pytest.approx(4.0, abs=1e-5)


def test_example3():
    assert Solution1619_MeanOfArrayAfterRemovingSomeElements().trimMean([6, 0, 7, 0, 7, 5, 7, 8, 3, 4, 0, 7, 8, 1, 6, 8, 1, 1, 2, 4, 8, 1, 9, 5, 4, 3, 8, 5, 10, 8, 6, 6, 1, 0, 6, 10, 8, 2, 3, 4]) == pytest.approx(4.77778, abs=1e-5)
