package org.example.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app.constants.ApplicationConstants;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/names")
public class HelloController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getQueryString();
        resp.setContentType("text/html");

        try (PrintWriter printWriter = resp.getWriter()){
            if (name == null) {
                printWriter.write(ApplicationConstants.basicHelloTemplate);
            }
           else {
                printWriter.write(String.format("""
                        <!DOCTYPE html>
                        <html lang="uk">
                        <head>
                            <meta charset="UTF-8">
                            <meta name="viewport" content="width=device-width, initial-scale=1.0">
                            <title>Вивід імені</title>
                        </head>
                        <body>
                        
                            <h1>%s</h1>
                        
                        </body>
                        </html>
                        """, name));
            }
        }


    }
}
