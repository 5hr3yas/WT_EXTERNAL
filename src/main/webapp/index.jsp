<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="header.jspf" />
<div class="page-container">
    <div class="hero">
        <h2>Welcome to VNRVJIET College Portal</h2>
        <p>Use the portal to add, edit, view, and delete student records with server-side validation and Hibernate persistence.</p>
        <a class="btn" href="students?action=new">Add New Student</a>
        <a class="btn btn-secondary" href="students">View Student List</a>
    </div>

    <div class="card">
        <h3>Features</h3>
        <ul>
            <li>Student record creation with required field validation</li>
            <li>Edit existing student details using a JSP form</li>
            <li>Delete student records safely</li>
            <li>Persistent storage through Hibernate and H2</li>
        </ul>
    </div>
</div>
<jsp:include page="footer.jspf" />
