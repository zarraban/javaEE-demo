package org.example.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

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
                            <h1>Total memory - %d</h1>
                            <h1>Free memory - %d</h1>
                            <h1>Max memory - %d</h1>
                            
                            </body>
                            </html>""",
                    curRuntime.availableProcessors(),
                    curRuntime.totalMemory(),
                    curRuntime.freeMemory(),
                    curRuntime.maxMemory()
            ));
        }
    }
}
