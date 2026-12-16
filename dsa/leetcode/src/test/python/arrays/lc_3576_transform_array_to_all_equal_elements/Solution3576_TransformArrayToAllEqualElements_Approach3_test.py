import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3576_transform_array_to_all_equal_elements/python'))

import pytest

from Solution3576_TransformArrayToAllEqualElements_Approach3 import Solution3576_TransformArrayToAllEqualElements_Approach3


def test_example1():
    assert Solution3576_TransformArrayToAllEqualElements_Approach3().canMakeEqual([1, -1, 1, -1, 1], 3) == True


def test_example2():
    assert Solution3576_TransformArrayToAllEqualElements_Approach3().canMakeEqual([-1, -1, -1, 1, 1, 1], 5) == False
