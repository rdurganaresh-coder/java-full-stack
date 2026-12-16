import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2569_handling_sum_queries_after_update/python'))

import pytest

from Solution2569_HandlingSumQueriesAfterUpdate import Solution2569_HandlingSumQueriesAfterUpdate


def test_example1():
    assert Solution2569_HandlingSumQueriesAfterUpdate().handleQuery([1, 0, 1], [0, 0, 0], [[1, 1, 1], [2, 1, 0], [3, 0, 0]]) == [3]


def test_example2():
    assert Solution2569_HandlingSumQueriesAfterUpdate().handleQuery([1], [5], [[2, 0, 0], [3, 0, 0]]) == [5]
