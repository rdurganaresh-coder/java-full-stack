import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2233_maximum_product_after_k_increments/python'))

import pytest

from Solution2233_MaximumProductAfterKIncrements_Approach1 import Solution2233_MaximumProductAfterKIncrements_Approach1


def test_example1():
    assert Solution2233_MaximumProductAfterKIncrements_Approach1().maximumProduct([0, 4], 5) == 20


def test_example2():
    assert Solution2233_MaximumProductAfterKIncrements_Approach1().maximumProduct([6, 3, 3, 2], 2) == 216
