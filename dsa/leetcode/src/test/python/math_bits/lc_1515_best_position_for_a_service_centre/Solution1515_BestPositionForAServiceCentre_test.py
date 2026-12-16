import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1515_best_position_for_a_service_centre/python'))

import pytest

from Solution1515_BestPositionForAServiceCentre import Solution1515_BestPositionForAServiceCentre


def test_example1():
    assert Solution1515_BestPositionForAServiceCentre().getMinDistSum([[0, 1], [1, 0], [1, 2], [2, 1]]) == pytest.approx(4.0, abs=1e-5)


def test_example2():
    assert Solution1515_BestPositionForAServiceCentre().getMinDistSum([[1, 1], [3, 3]]) == pytest.approx(2.82843, abs=1e-5)
