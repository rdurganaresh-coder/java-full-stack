import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0552_student_attendance_record_ii/python'))

import pytest

from Solution0552_StudentAttendanceRecordIi_Approach3 import Solution0552_StudentAttendanceRecordIi_Approach3


def test_example1():
    assert Solution0552_StudentAttendanceRecordIi_Approach3().checkRecord(2) == 8


def test_example2():
    assert Solution0552_StudentAttendanceRecordIi_Approach3().checkRecord(1) == 3


def test_example3():
    assert Solution0552_StudentAttendanceRecordIi_Approach3().checkRecord(10101) == 183236316
