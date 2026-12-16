import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3379_transformed_array/python'))

import pytest

from Solution3379_TransformedArray_Approach1 import Solution3379_TransformedArray_Approach1


def test_example1():
    assert Solution3379_TransformedArray_Approach1().constructTransformedArray([3, -2, 1, 1]) == [1, 1, 1, 3]


def test_example2():
    assert Solution3379_TransformedArray_Approach1().constructTransformedArray([-1, 4, -1]) == [-1, -1, 4]
