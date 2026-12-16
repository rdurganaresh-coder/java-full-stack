import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2327_number_of_people_aware_of_a_secret/python'))

import pytest

from Solution2327_NumberOfPeopleAwareOfASecret_Approach2 import Solution2327_NumberOfPeopleAwareOfASecret_Approach2


def test_example1():
    assert Solution2327_NumberOfPeopleAwareOfASecret_Approach2().peopleAwareOfSecret(6, 2, 4) == 5


def test_example2():
    assert Solution2327_NumberOfPeopleAwareOfASecret_Approach2().peopleAwareOfSecret(4, 1, 3) == 6
