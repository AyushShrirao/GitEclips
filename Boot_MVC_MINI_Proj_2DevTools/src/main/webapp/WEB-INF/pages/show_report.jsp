<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"  %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="color:green;text-align:center">Show report page</h1>
<c:choose>
     <c:when test="${!empty doctorsList}">
            <table bgcolor="cyan" align="center" border="1">
            <tr> <th>id</th>
            <th>Name</th>
             <th>Specialization</th>
            <th>Fee</th>
             <th>Qualification</th>
            <th>Operartions</th>
            </tr>
            <c:forEach var="doc" items="${doctorsList}">
                <tr>
                   <td>${doc.did}</td>
                   <td>${doc.dname}</td>
                   <td>${doc.specialization}</td>
                   <td>${doc.fee}</td>
                   <td>${doc.qlfy}</td>
                   <td>
                   <a href="edit?no=${doc.did}">edit</a> &nbsp;&nbsp;
                   <a href="delete?no=${doc.did}" onclick="return confirm('Do you really want to delete the record?')">delete</a>
                   </td>
                </tr> 
            </c:forEach>
            </table>
     </c:when> 
<c:otherwise>
     <h1 style="color:red;text-align:center">No Doctors Are Found</h1>
</c:otherwise>
</c:choose>
<h1 style="color:pink;text-align:center">${resultMsg}</h1>
<h1 style=color:"red";text-align:"center"> <a href="register">Add Doctor</a></h1>
<h1 style=color:"red";text-align:"center"> <a href="./">Home</a></h1>

</body>
</html>