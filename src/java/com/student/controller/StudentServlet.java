package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "StudentServlet", urlPatterns = {"/students"})
public class StudentServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // 1. Get student list from DAO
            List<Student> listStudents = studentDAO.getAllStudents();

            // 2. Store the list inside the request
            request.setAttribute("studentList", listStudents);

            // 3. Forward request to JSP page
            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("list-students.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Database error while fetching students", e);
        }
    }
}