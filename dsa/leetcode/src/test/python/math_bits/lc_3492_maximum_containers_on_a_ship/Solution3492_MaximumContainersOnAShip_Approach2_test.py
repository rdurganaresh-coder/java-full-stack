import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3492_maximum_containers_on_a_ship/python'))

import pytest

from Solution3492_MaximumContainersOnAShip_Approach2 import Solution3492_MaximumContainersOnAShip_Approach2


def test_example1():
    assert Solution3492_MaximumContainersOnAShip_Approach2().maxContainers(2, 3, 15) == 4


def test_example2():
    assert Solution3492_MaximumContainersOnAShip_Approach2().maxContainers(3, 5, 20) == 4
