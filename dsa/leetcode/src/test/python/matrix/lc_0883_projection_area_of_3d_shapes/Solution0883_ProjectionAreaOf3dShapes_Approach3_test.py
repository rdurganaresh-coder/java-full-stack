import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0883_projection_area_of_3d_shapes/python'))

import pytest

from Solution0883_ProjectionAreaOf3dShapes_Approach3 import Solution0883_ProjectionAreaOf3dShapes_Approach3


def test_example1():
    assert Solution0883_ProjectionAreaOf3dShapes_Approach3().projectionArea([[1, 2], [3, 4]]) == 17


def test_example2():
    assert Solution0883_ProjectionAreaOf3dShapes_Approach3().projectionArea([[2]]) == 5


def test_example3():
    assert Solution0883_ProjectionAreaOf3dShapes_Approach3().projectionArea([[1, 0], [0, 2]]) == 8
