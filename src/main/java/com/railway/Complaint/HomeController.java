package com.railway.Complaint;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return """
            <html>
            <head>
                <title>Smart Campus Complaint Management</title>
            </head>
            <body style="font-family: Arial; text-align: center; margin-top: 100px;">
                <h1>Smart Campus Complaint Management System</h1>
                <h2>Welcome!</h2>
                <p>Submit and manage campus complaints easily.</p>
                <p>Application Status: Running Successfully</p>
            </body>
            </html>
            """;
    }
}
