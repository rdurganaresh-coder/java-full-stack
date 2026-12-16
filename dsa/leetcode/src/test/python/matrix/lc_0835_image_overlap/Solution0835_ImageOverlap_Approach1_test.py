import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0835_image_overlap/python'))

import pytest

from Solution0835_ImageOverlap_Approach1 import Solution0835_ImageOverlap_Approach1


def test_example1():
    assert Solution0835_ImageOverlap_Approach1().largestOverlap([[1, 1, 0], [0, 1, 0], [0, 1, 0]], [[0, 0, 0], [0, 1, 1], [0, 0, 1]]) == 3


def test_example2():
    assert Solution0835_ImageOverlap_Approach1().largestOverlap([[1]], [[1]]) == 1


def test_example3():
    assert Solution0835_ImageOverlap_Approach1().largestOverlap([[0]], [[0]]) == 0
