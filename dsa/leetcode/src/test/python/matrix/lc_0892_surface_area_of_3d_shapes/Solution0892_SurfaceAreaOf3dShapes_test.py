import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0892_surface_area_of_3d_shapes/python'))

import pytest

from Solution0892_SurfaceAreaOf3dShapes import Solution0892_SurfaceAreaOf3dShapes


def test_example1():
    assert Solution0892_SurfaceAreaOf3dShapes().surfaceArea([[1, 2], [3, 4]]) == 34


def test_example2():
    assert Solution0892_SurfaceAreaOf3dShapes().surfaceArea([[1, 1, 1], [1, 0, 1], [1, 1, 1]]) == 32


def test_example3():
    assert Solution0892_SurfaceAreaOf3dShapes().surfaceArea([[2, 2, 2], [2, 1, 2], [2, 2, 2]]) == 46
