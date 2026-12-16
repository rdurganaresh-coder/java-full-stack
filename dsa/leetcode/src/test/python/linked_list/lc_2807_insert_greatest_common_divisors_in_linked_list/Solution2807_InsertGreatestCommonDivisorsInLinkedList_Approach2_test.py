import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_2807_insert_greatest_common_divisors_in_linked_list/python'))

import pytest

from Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2 import Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2


def test_example1():
    assert Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2().insertGreatestCommonDivisors([18, 6, 10, 3]) == [18, 6, 6, 2, 10, 1, 3]


def test_example2():
    assert Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2().insertGreatestCommonDivisors([7]) == [7]
