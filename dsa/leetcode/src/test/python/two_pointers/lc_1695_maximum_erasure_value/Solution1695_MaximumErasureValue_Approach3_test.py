import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1695_maximum_erasure_value/python'))

import pytest

from Solution1695_MaximumErasureValue_Approach3 import Solution1695_MaximumErasureValue_Approach3


def test_example1():
    assert Solution1695_MaximumErasureValue_Approach3().maximumUniqueSubarray([4, 2, 4, 5, 6]) == 17


def test_example2():
    assert Solution1695_MaximumErasureValue_Approach3().maximumUniqueSubarray([5, 2, 1, 2, 5, 2, 1, 2, 5]) == 8
