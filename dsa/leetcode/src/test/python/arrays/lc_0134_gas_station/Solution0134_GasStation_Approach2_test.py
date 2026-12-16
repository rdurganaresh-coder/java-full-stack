import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0134_gas_station/python'))

import pytest

from Solution0134_GasStation_Approach2 import Solution0134_GasStation_Approach2


def test_example1():
    assert Solution0134_GasStation_Approach2().canCompleteCircuit([1, 2, 3, 4, 5], [3, 4, 5, 1, 2]) == 3


def test_example2():
    assert Solution0134_GasStation_Approach2().canCompleteCircuit([2, 3, 4], [3, 4, 3]) == -1
