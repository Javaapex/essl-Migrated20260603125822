```java
package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    public void setup() {
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
    }

    @Test
    public void testBuildSummary() {
        assertEquals("Employee (Manual)", attendanceController.buildSummary(1, "Manual"));
        assertEquals("1 Employee", attendanceController.buildSummary(1, "Cron"));
        assertEquals("2 Employees (Manual)", attendanceController.buildSummary(2, "Manual"));
        assertEquals("2 Employees", attendanceController.buildSummary(2, "Cron"));
    }

    @Test
    public void testBuildSummaryEdgeCases() {
        assertEquals("1 Employee", attendanceController.buildSummary(1, null));
        assertEquals("1 Employee", attendanceController.buildSummary(1, ""));
        assertEquals("1 Employee", attendanceController.buildSummary(1, "   "));
    }

    @Test
    public void testFetchAttendance() throws Exception {
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(attendanceService.processSoapData(rawData)).thenReturn(new ArrayList<>());
        when(SoapParser.parse(SOAPMessageFactory.createMessage())).thenReturn(rawData);
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        assertEquals(new ArrayList<>(), attendanceController.fetchAttendance("2022-01-01"));
    }

    @Test
    public void testFetchAttendanceNullDate() throws Exception {
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(SoapParser.parse(SOAPMessageFactory.createMessage())).thenReturn(new ArrayList<>());
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        assertEquals(new ArrayList<>(), attendanceController.fetchAttendance(null));
    }

    @Test
    public void testGetAttendanceDaily() {
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(SoapParser.parse(SOAPMessageFactory.createMessage())).thenReturn(new ArrayList<>());
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance("2022-01-01", "daily");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().get("summary"));
        assertEquals(new ArrayList<>(), response.getBody().get("records"));
    }

    @Test
    public void testGetAttendanceWeekly() {
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(SoapParser.parse(SOAPMessageFactory.createMessage())).thenReturn(new ArrayList<>());
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance("2022-01-01", "weekly");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().get("summary"));
        assertEquals(new ArrayList<>(), response.getBody().get("records"));
        assertEquals(LocalDate.of(2022, 1, 3), response.getBody().get("weekStart"));
        assertEquals(LocalDate.of(2022, 1, 9), response.getBody().get("weekEnd"));
    }

    @Test
    public void testSendEmail() {
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");
        ResponseEntity<Map<String, Object>> response = attendanceController.sendEmail(req);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(false, response.getBody().get("success"));
        assertEquals("'to' recipient list is required", response.getBody().get("message"));
    }

    @Test
    public void testSendEmailSuccess() {
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");
        req.cc = new ArrayList<>();
        req.cc.add("test2@example.com");
        req.subject = "Test Subject";
        req.htmlBody = "Test Body";
        ResponseEntity<Map<String, Object>> response = attendanceController.sendEmail(req);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().get("success"));
    }

    @Test
    public void testGetHistory() {
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);
        ResponseEntity<List<HistoryEntry>> response = attendanceController.getHistory();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(new ArrayList<>(), response.getBody());
    }

    @Test
    public void testGetHistoryEmptyLogs() {
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);
        ResponseEntity<List<HistoryEntry>> response = attendanceController.getHistory();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(new ArrayList<>(), response.getBody());
    }

    @Test
    public void testGetHistoryNullLogs() {
        when(reportLogService.findAll()).thenReturn(null);
        ResponseEntity<List<HistoryEntry>> response = attendanceController.getHistory();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
```