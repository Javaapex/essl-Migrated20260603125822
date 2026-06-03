```java
package com.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertEquals(userId, attendanceRecord.getUserId());
    }

    @Test
    void testSetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertEquals(userId, attendanceRecord.getUserId());
    }

    @Test
    void testGetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertEquals(userName, attendanceRecord.getUserName());
    }

    @Test
    void testSetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertEquals(userName, attendanceRecord.getUserName());
    }

    @Test
    void testGetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertEquals(date, attendanceRecord.getDate());
    }

    @Test
    void testSetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertEquals(date, attendanceRecord.getDate());
    }

    @Test
    void testGetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(inTime, attendanceRecord.getInTime());
    }

    @Test
    void testSetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(inTime, attendanceRecord.getInTime());
    }

    @Test
    void testGetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(outTime, attendanceRecord.getOutTime());
    }

    @Test
    void testSetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(outTime, attendanceRecord.getOutTime());
    }

    @Test
    void testGetDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("6h 4m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("6h 4m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullInTime() {
        attendanceRecord.setOutTime(LocalDateTime.now());
        assertThrows(NullPointerException.class, () -> attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullOutTime() {
        attendanceRecord.setInTime(LocalDateTime.now());
        assertThrows(NullPointerException.class, () -> attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationBothNull() {
        assertThrows(NullPointerException.class, () -> attendanceRecord.getDuration());
    }
}
```