package com.vistula.studentcrud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/info -> information about the application.
 * The record is converted to JSON automatically:
 * {"studentId":"72661","applicationName":"Student CRUD REST API","version":"1.0.0"}
 */
@RestController
public class InfoController {

    public record AppInfo(String studentId, String applicationName, String version) {
    }

    @GetMapping("/api/info")
    public AppInfo info() {
        return new AppInfo("72661", "Student CRUD REST API", "1.0.0");
    }
}
