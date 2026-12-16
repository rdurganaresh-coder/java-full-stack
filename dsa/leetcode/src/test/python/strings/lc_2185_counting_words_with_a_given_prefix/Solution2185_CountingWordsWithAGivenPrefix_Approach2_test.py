import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2185_counting_words_with_a_given_prefix/python'))

import pytest

from Solution2185_CountingWordsWithAGivenPrefix_Approach2 import Solution2185_CountingWordsWithAGivenPrefix_Approach2


def test_example1():
    assert Solution2185_CountingWordsWithAGivenPrefix_Approach2().prefixCount(['pay', 'attention', 'practice', 'attend'], 'at') == 2


def test_example2():
    assert Solution2185_CountingWordsWithAGivenPrefix_Approach2().prefixCount(['leetcode', 'win', 'loops', 'success'], 'code') == 0
