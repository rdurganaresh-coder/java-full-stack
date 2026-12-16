import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/python'))

import pytest

from Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2 import Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2


def test_example1():
    assert Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2().minSwaps('][][') == 1


def test_example2():
    assert Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2().minSwaps(']]][[[') == 2


def test_example3():
    assert Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2().minSwaps('[]') == 0
