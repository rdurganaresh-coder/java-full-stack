import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1319_number_of_operations_to_make_network_connected/python'))

import pytest

from Solution1319_NumberOfOperationsToMakeNetworkConnected import Solution1319_NumberOfOperationsToMakeNetworkConnected


def test_example1():
    assert Solution1319_NumberOfOperationsToMakeNetworkConnected().makeConnected(4, [[0, 1], [0, 2], [1, 2]]) == 1


def test_example2():
    assert Solution1319_NumberOfOperationsToMakeNetworkConnected().makeConnected(6, [[0, 1], [0, 2], [0, 3], [1, 2], [1, 3]]) == 2


def test_example3():
    assert Solution1319_NumberOfOperationsToMakeNetworkConnected().makeConnected(6, [[0, 1], [0, 2], [0, 3], [1, 2]]) == -1
