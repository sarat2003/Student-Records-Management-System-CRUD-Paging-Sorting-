<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>






<h1 style="color: red;text-align: center;">Welcome to Home Pages!!!!!</h1>

<h2 style=";text-align: center;"><a href="view">getAll</a></h4>
<h2 style="text-align: center;"><a href="add">addStd</a></h4>

<h3 style="text-align: center;"> ${smsg}</h3>
<div style="text-align: center;">
<form action="serch" method="post">
<input type="text" name="sname" placeholder="search">

<input type="submit" value="search">

</form>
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
    <c:forEach var="std" items="${emsg}">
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
</div>



