<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="header.jspf" />
<div class="page-container">
    <div class="card">
        <h2>${formTitle}</h2>

        <c:if test="${not empty errors}">
            <div class="error-box">
                <strong>Please fix the following issues:</strong>
                <ul>
                    <c:forEach items="${errors}" var="error">
                        <li>${error.value}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>

        <form action="students" method="post">
            <input type="hidden" name="id" value="${student.id}" />
            <input type="hidden" name="action" value="${action}" />

            <div class="field-group">
                <label for="name">Student Name</label>
                <input id="name" name="name" type="text" required value="${student.name}" />
            </div>

            <div class="field-group">
                <label for="email">Email Address</label>
                <input id="email" name="email" type="email" required value="${student.email}" />
            </div>

            <div class="field-group">
                <label for="department">Department</label>
                <input id="department" name="department" type="text" required value="${student.department}" />
            </div>

            <div class="field-group">
                <label for="year">Year</label>
                <input id="year" name="year" type="number" required min="1" max="5" value="${student.year}" />
            </div>

            <div class="field-group">
                <label for="cgpa">CGPA</label>
                <input id="cgpa" name="cgpa" type="number" required step="0.01" min="0.0" max="10.0" value="${student.cgpa}" />
            </div>

            <div class="form-actions">
                <button class="btn" type="submit">Save Student</button>
                <a class="action-link btn-secondary" href="students">Cancel</a>
            </div>
        </form>
    </div>
</div>
<jsp:include page="footer.jspf" />
