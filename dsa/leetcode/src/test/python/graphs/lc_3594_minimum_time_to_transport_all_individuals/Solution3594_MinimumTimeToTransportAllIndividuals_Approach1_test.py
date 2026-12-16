import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3594_minimum_time_to_transport_all_individuals/python'))

import pytest

from Solution3594_MinimumTimeToTransportAllIndividuals_Approach1 import Solution3594_MinimumTimeToTransportAllIndividuals_Approach1


def test_example1():
    assert Solution3594_MinimumTimeToTransportAllIndividuals_Approach1().minTime(1, 1, 2, [5], [1.0, 1.3]) == pytest.approx(5.0, abs=1e-5)


def test_example2():
    assert Solution3594_MinimumTimeToTransportAllIndividuals_Approach1().minTime(3, 2, 3, [2, 5, 8], [1.0, 1.5, 0.75]) == pytest.approx(14.5, abs=1e-5)


def test_example3():
    assert Solution3594_MinimumTimeToTransportAllIndividuals_Approach1().minTime(2, 1, 2, [10, 10], [2.0, 2.0]) == pytest.approx(-1.0, abs=1e-5)
