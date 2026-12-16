import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3355_zero_array_transformation_i/python'))

import pytest

from Solution3355_ZeroArrayTransformationI_Approach1 import Solution3355_ZeroArrayTransformationI_Approach1


def test_example1():
    assert Solution3355_ZeroArrayTransformationI_Approach1().isZeroArray([1, 0, 1], [[0, 2]]) == True


def test_example2():
    assert Solution3355_ZeroArrayTransformationI_Approach1().isZeroArray([4, 3, 2, 1], [[1, 3], [0, 2]]) == False
