package org.example.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.util.Arrays;

@WebServlet("/details")
public class SystemDetailsController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Runtime curRuntime = Runtime.getRuntime();
        resp.setContentType("text/html");

        try (PrintWriter printWriter = resp.getWriter()) {
            printWriter.write(String.format("""
                            <!DOCTYPE html>
                            <html lang="uk">
                            <head>
                            <meta charset="UTF-8">
                            <meta name="viewport" content="width=device-width, initial-scale=1.0">
                            <title>Вивід параментрів системи</title>
                            </head>
                            <body>
                            
                            <h1>Available Processors - %d</h1>
                            <h1>Total memory - %.2f MB</h1>
                            <h1>Free memory - %.2f MB</h1>
                            <h1>Max memory - %.2f MB</h1>
                            <h1>OS Name - %s </h1>
                            <h1>IP information - %s : %s</h1>
                            
                            </body>
                            </html>""",
                    curRuntime.availableProcessors(),
                    convertToMBytes(curRuntime.totalMemory()),
                    convertToMBytes(curRuntime.freeMemory()),
                    convertToMBytes(curRuntime.maxMemory()),
                    System.getProperty("os.name"),
                    InetAddress.getLocalHost().getHostName(),
                    InetAddress.getLocalHost().getHostAddress()

                    ));

        }
    }

    private float convertToMBytes(float bytes) {
        return (bytes / 1024) / 1024;
    }
}
