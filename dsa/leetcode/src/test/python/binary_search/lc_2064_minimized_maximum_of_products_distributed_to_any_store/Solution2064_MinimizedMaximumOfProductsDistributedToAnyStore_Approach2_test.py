import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2064_minimized_maximum_of_products_distributed_to_any_store/python'))

import pytest

from Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2 import Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2


def test_example1():
    assert Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2().minimizedMaximum(6, [11, 6]) == 3


def test_example2():
    assert Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2().minimizedMaximum(7, [15, 10, 10]) == 5


def test_example3():
    assert Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2().minimizedMaximum(1, [100000]) == 100000
