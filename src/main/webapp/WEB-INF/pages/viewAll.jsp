<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color: red; text-align: center;">
    Report page By Student!!! Page No : ${currentPage}
</h1>

<table border="1" bgcolor="yellow" align="center">
    <tr bgcolor="cyan">
        <th>RollNo</th>
        <th>Name</th>
        <th>DepartMent</th>
        <th>Sem</th>
        <th>Gpa</th>
        <th>Email</th>
        <th>Operation</th>
    </tr>

    <!-- Page<Student> content iteration -->
    <c:forEach var="std" items="${stdData.content}">
        <tr>
            <td>${std.rollNo}</td>
            <td>${std.sname}</td>
            <td>${std.sdept}</td>
            <td>${std.sem}</td>
            <td>${std.gpa}</td>
            <td>${std.email}</td>
            <td>
                <a href="edit?no=${std.rollNo}">Edit</a> |
                <a href="delete?no=${std.rollNo}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

<center>
<c:if test="${stdData.hasPrevious()}">
    <a href="view?page=${currentPage }"> previous</a>&nbsp;&nbsp;
    </c:if>
<c:if test="${stdData.isFirst()}">
    <a href="view?page=0"> first</a>&nbsp;&nbsp;
    </c:if>
    <c:forEach var="i" begin="0" end="${totalPages}">
        [<a href="view?page=${i}">${i + 1}</a>]&nbsp;&nbsp;&nbsp;
    </c:forEach>
    
    
    <c:if test="${stdData.isLast()}">
    <a href="view?page=${totalPages }"> Last</a>&nbsp;&nbsp;
    </c:if>
    <c:if test="${stdData.hasNext()}">
    <a href="view?page=${currentPage}"> next</a>
    </c:if>
</center>
<center>
<h1>${umsg}</h1>
<h1>${dmsg}</h1>
</center>
<c:if test="${empty stdData.content}">
    <h3 style="text-align: center; color: blue;">
        No student records found.
    </h3>
</c:if>
