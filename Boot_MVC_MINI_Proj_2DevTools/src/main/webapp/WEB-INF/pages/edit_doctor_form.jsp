<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h1 style="color:green;text-align:center">Doctor Details Edit Pages</h1>
   
   <frm:form modelAttribute="DocVO" >
   <table align="center" bgcolor:"yellow">
         <tr>
             <td>Doctor ID</td>
             <td><frm:input type="text" path="did" readonly="true"/></td>
         </tr>
           <tr>
             <td>Doctor Name</td>
             <td><frm:input type="text" path="dname" /></td>
         </tr>
           <tr>
             <td>specializatioin</td>
             <td><frm:input type="text" path="specialization" /></td>
         </tr>
           <tr>
             <td>Fee</td>
             <td><frm:input type="text" path="fee"/></td>
         </tr>
           <tr>
             <td>Qualification</td>
             <td><frm:input type="text" path="qlfy" /></td>
         </tr>
           <tr>
             <td><input type="submit" value="Edit Doctor Details"></td>
             <td><input type="reset" value="Cancel"></td>
         </tr>
   </table>
   </frm:form>
</body>
</html>