package com.classmanagement.backend.service.excel;

import com.classmanagement.backend.dto.attendance.AttendanceExportRow;
import com.classmanagement.backend.entity.enums.AttendanceStatus;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AttendanceExcelExporterTest {
    @Test
    void exportIncludesAbsenceAndLateReasonsInTheirOwnColumn() throws Exception {
        var rows = List.of(
                AttendanceExportRow.builder()
                        .studentCode("HS001")
                        .fullName("Nguyễn An")
                        .status(AttendanceStatus.ABSENT)
                        .reason("Bị ốm")
                        .build(),
                AttendanceExportRow.builder()
                        .studentCode("HS002")
                        .fullName("Trần Bình")
                        .status(AttendanceStatus.LATE)
                        .reason("Kẹt xe")
                        .build(),
                AttendanceExportRow.builder()
                        .studentCode("HS003")
                        .fullName("Lê Chi")
                        .status(AttendanceStatus.PRESENT)
                        .reason("")
                        .build());

        byte[] file = new AttendanceExcelExporter().export(rows);

        try (var workbook = WorkbookFactory.create(new ByteArrayInputStream(file))) {
            var sheet = workbook.getSheet("Điểm danh");
            assertEquals("Lý do vắng/trễ", sheet.getRow(0).getCell(3).getStringCellValue());
            assertEquals("Bị ốm", sheet.getRow(1).getCell(3).getStringCellValue());
            assertEquals("Kẹt xe", sheet.getRow(2).getCell(3).getStringCellValue());
            assertEquals("", sheet.getRow(3).getCell(3).getStringCellValue());
        }
    }
}
