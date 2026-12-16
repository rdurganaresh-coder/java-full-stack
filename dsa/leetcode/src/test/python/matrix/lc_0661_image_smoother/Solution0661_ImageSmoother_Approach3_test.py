import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0661_image_smoother/python'))

import pytest

from Solution0661_ImageSmoother_Approach3 import Solution0661_ImageSmoother_Approach3


def test_example1():
    assert Solution0661_ImageSmoother_Approach3().imageSmoother([[1, 1, 1], [1, 0, 1], [1, 1, 1]]) == [[0, 0, 0], [0, 0, 0], [0, 0, 0]]


def test_example2():
    assert Solution0661_ImageSmoother_Approach3().imageSmoother([[100, 200, 100], [200, 50, 200], [100, 200, 100]]) == [[137, 141, 137], [141, 138, 141], [137, 141, 137]]
