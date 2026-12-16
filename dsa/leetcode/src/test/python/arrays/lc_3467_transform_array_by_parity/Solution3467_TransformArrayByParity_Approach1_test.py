import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3467_transform_array_by_parity/python'))

import pytest

from Solution3467_TransformArrayByParity_Approach1 import Solution3467_TransformArrayByParity_Approach1


def test_example1():
    assert Solution3467_TransformArrayByParity_Approach1().transformArray([4, 3, 2, 1]) == [0, 0, 1, 1]


def test_example2():
    assert Solution3467_TransformArrayByParity_Approach1().transformArray([1, 5, 1, 4, 2]) == [0, 0, 1, 1, 1]
