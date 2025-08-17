<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color: red; text-align: center;">Welcome to UpdatePage!!!!</h1>

<form action="edit" method="post" modelAttribute="st">
    <input type="hidden" name="rollNo" value="${st.rollNo}">

    <table>
    <tr>
        <td>Student Name:</td>
        <td><input type="text" name="sname" value="${st.sname}"></td>
    </tr>
    <tr>
        <td>Student Dept:</td>
        <td><input type="text" name="sdept" value="${st.sdept}"></td>
    </tr>
    <tr>
        <td>Student Semester:</td>
        <td><input type="text" name="sem" value="${st.sem}"></td>
    </tr>
    <tr>
        <td>Student GPA:</td>
        <td><input type="text" name="gpa" value="${st.gpa}"></td>
    </tr>
    <tr>
        <td>Student Email:</td>
        <td><input type="text" name="email" value="${st.email}"></td>
    </tr>
    <tr>
        <td><input type="submit" value="Update"></td>
    </tr>
    </table>
</form>
