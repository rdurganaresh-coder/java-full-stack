import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1620_coordinate_with_maximum_network_quality/python'))

import pytest

from Solution1620_CoordinateWithMaximumNetworkQuality_Approach3 import Solution1620_CoordinateWithMaximumNetworkQuality_Approach3


def test_example1():
    assert Solution1620_CoordinateWithMaximumNetworkQuality_Approach3().bestCoordinate([[1, 2, 5], [2, 1, 7], [3, 1, 9]], 2) == [2, 1]


def test_example2():
    assert Solution1620_CoordinateWithMaximumNetworkQuality_Approach3().bestCoordinate([[23, 11, 21]], 9) == [23, 11]


def test_example3():
    assert Solution1620_CoordinateWithMaximumNetworkQuality_Approach3().bestCoordinate([[1, 2, 13], [2, 1, 7], [0, 1, 9]], 2) == [1, 2]
