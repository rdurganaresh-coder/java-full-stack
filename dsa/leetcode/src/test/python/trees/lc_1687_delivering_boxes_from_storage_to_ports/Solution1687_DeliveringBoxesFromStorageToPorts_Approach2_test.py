import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1687_delivering_boxes_from_storage_to_ports/python'))

import pytest

from Solution1687_DeliveringBoxesFromStorageToPorts_Approach2 import Solution1687_DeliveringBoxesFromStorageToPorts_Approach2


def test_example1():
    assert Solution1687_DeliveringBoxesFromStorageToPorts_Approach2().boxDelivering([[1, 1], [2, 1], [1, 1]], 2, 3, 3) == 4


def test_example2():
    assert Solution1687_DeliveringBoxesFromStorageToPorts_Approach2().boxDelivering([[1, 2], [3, 3], [3, 1], [3, 1], [2, 4]], 3, 3, 6) == 6


def test_example3():
    assert Solution1687_DeliveringBoxesFromStorageToPorts_Approach2().boxDelivering([[1, 4], [1, 2], [2, 1], [2, 1], [3, 2], [3, 4]], 3, 6, 7) == 6
