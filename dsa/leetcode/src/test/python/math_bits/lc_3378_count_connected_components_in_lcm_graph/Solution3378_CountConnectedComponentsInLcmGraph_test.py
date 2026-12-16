import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3378_count_connected_components_in_lcm_graph/python'))

import pytest

from Solution3378_CountConnectedComponentsInLcmGraph import Solution3378_CountConnectedComponentsInLcmGraph


def test_example1():
    assert Solution3378_CountConnectedComponentsInLcmGraph().countComponents([2, 4, 8, 3, 9], 5) == 4


def test_example2():
    assert Solution3378_CountConnectedComponentsInLcmGraph().countComponents([2, 4, 8, 3, 9, 12], 10) == 2
