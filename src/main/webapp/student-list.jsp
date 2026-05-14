<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="header.jspf" />
<div class="page-container">
    <div class="card">
        <h2>Student Records</h2>
        <p>Manage student records for VNRVJIET college.</p>
        <a class="btn" href="students?action=new">Add New Student</a>
        <div class="table-wrapper">
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Department</th>
                    <th>Year</th>
                    <th>CGPA</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${empty students}">
                        <tr>
                            <td colspan="7">No student records found. Add the first record to begin.</td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach items="${students}" var="student">
                            <tr>
                                <td>${student.id}</td>
                                <td>${student.name}</td>
                                <td>${student.email}</td>
                                <td>${student.department}</td>
                                <td>${student.year}</td>
                                <td>${student.cgpa}</td>
                                <td>
                                    <a class="action-link" href="students?action=edit&id=${student.id}">Edit</a>
                                    <a class="action-link btn-secondary" href="students?action=delete&id=${student.id}" onclick="return confirm('Delete this student record?');">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>
</div>
<jsp:include page="footer.jspf" />
