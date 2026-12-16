import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3295_report_spam_message/python'))

import pytest

from Solution3295_ReportSpamMessage import Solution3295_ReportSpamMessage


def test_example1():
    assert Solution3295_ReportSpamMessage().reportSpam(['hello', 'world', 'leetcode'], ['world', 'hello']) == True


def test_example2():
    assert Solution3295_ReportSpamMessage().reportSpam(['hello', 'programming', 'fun'], ['world', 'programming', 'leetcode']) == False
