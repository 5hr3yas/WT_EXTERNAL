package com.vnrvjiet.portal;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private final StudentDao studentDao = new StudentDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "new":
                request.setAttribute("student", new Student());
                request.setAttribute("formTitle", "Add New Student");
                request.setAttribute("action", "create");
                request.getRequestDispatcher("student-form.jsp").forward(request, response);
                break;
            case "edit":
                int editId = parseId(request.getParameter("id"));
                Student existingStudent = studentDao.findById(editId);
                if (existingStudent == null) {
                    response.sendRedirect(request.getContextPath() + "/students");
                    return;
                }
                request.setAttribute("student", existingStudent);
                request.setAttribute("formTitle", "Edit Student");
                request.setAttribute("action", "update");
                request.getRequestDispatcher("student-form.jsp").forward(request, response);
                break;
            case "delete":
                int deleteId = parseId(request.getParameter("id"));
                Student studentToRemove = studentDao.findById(deleteId);
                if (studentToRemove != null) {
                    studentDao.delete(studentToRemove);
                }
                response.sendRedirect(request.getContextPath() + "/students");
                break;
            default:
                listStudents(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "create";
        }

        Student student = new Student();
        String idValue = request.getParameter("id");
        student.setName(request.getParameter("name"));
        student.setEmail(request.getParameter("email"));
        student.setDepartment(request.getParameter("department"));
        student.setYear(parseId(request.getParameter("year")));
        student.setCgpa(parseDouble(request.getParameter("cgpa")));

        Map<String, String> errors = validateStudent(student);
        if (!errors.isEmpty()) {
            if (idValue != null && !idValue.isEmpty()) {
                student.setId(parseId(idValue));
            }
            request.setAttribute("errors", errors);
            request.setAttribute("student", student);
            request.setAttribute("formTitle", "create".equals(action) ? "Add New Student" : "Edit Student");
            request.setAttribute("action", action);
            request.getRequestDispatcher("student-form.jsp").forward(request, response);
            return;
        }

        if ("update".equals(action) && idValue != null && !idValue.isEmpty()) {
            student.setId(parseId(idValue));
            studentDao.update(student);
        } else {
            studentDao.save(student);
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }

    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("students", studentDao.findAll());
        request.getRequestDispatcher("student-list.jsp").forward(request, response);
    }

    private int parseId(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private Map<String, String> validateStudent(Student student) {
        Map<String, String> errors = new HashMap<>();

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            errors.put("name", "Student name is required.");
        }
        if (student.getEmail() == null || student.getEmail().trim().isEmpty()) {
            errors.put("email", "Email address is required.");
        } else if (!student.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            errors.put("email", "Enter a valid email address.");
        }
        if (student.getDepartment() == null || student.getDepartment().trim().isEmpty()) {
            errors.put("department", "Department is required.");
        }
        if (student.getYear() < 1 || student.getYear() > 5) {
            errors.put("year", "Year must be between 1 and 5.");
        }
        if (student.getCgpa() < 0.0 || student.getCgpa() > 10.0) {
            errors.put("cgpa", "CGPA must be between 0.0 and 10.0.");
        }

        return errors;
    }
}
