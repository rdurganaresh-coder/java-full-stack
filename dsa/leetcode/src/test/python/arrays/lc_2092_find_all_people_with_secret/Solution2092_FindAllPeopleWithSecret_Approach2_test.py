import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2092_find_all_people_with_secret/python'))

import pytest

from Solution2092_FindAllPeopleWithSecret_Approach2 import Solution2092_FindAllPeopleWithSecret_Approach2


def test_example1():
    assert sorted(map(repr, Solution2092_FindAllPeopleWithSecret_Approach2().findAllPeople(6, [[1, 2, 5], [2, 3, 8], [1, 5, 10]], 1))) == sorted(map(repr, [0, 1, 2, 3, 5]))


def test_example2():
    assert sorted(map(repr, Solution2092_FindAllPeopleWithSecret_Approach2().findAllPeople(4, [[3, 1, 3], [1, 2, 2], [0, 3, 3]], 3))) == sorted(map(repr, [0, 1, 3]))


def test_example3():
    assert sorted(map(repr, Solution2092_FindAllPeopleWithSecret_Approach2().findAllPeople(5, [[3, 4, 2], [1, 2, 1], [2, 3, 1]], 1))) == sorted(map(repr, [0, 1, 2, 3, 4]))
