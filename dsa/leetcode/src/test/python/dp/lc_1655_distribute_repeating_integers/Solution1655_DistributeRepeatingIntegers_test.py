import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1655_distribute_repeating_integers/python'))

import pytest

from Solution1655_DistributeRepeatingIntegers import Solution1655_DistributeRepeatingIntegers


def test_example1():
    assert Solution1655_DistributeRepeatingIntegers().canDistribute([1, 2, 3, 4], [2]) == False


def test_example2():
    assert Solution1655_DistributeRepeatingIntegers().canDistribute([1, 2, 3, 3], [2]) == True


def test_example3():
    assert Solution1655_DistributeRepeatingIntegers().canDistribute([1, 1, 2, 2], [2, 2]) == True
