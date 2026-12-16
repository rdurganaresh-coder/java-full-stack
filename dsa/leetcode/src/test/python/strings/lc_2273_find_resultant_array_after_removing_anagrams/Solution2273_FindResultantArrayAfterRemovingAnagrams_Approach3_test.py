import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2273_find_resultant_array_after_removing_anagrams/python'))

import pytest

from Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3 import Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3


def test_example1():
    assert Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3().removeAnagrams(['abba', 'baba', 'bbaa', 'cd', 'cd']) == ['abba', 'cd']


def test_example2():
    assert Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3().removeAnagrams(['a', 'b', 'c', 'd', 'e']) == ['a', 'b', 'c', 'd', 'e']
