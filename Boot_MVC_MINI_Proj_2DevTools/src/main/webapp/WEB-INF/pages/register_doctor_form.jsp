<%@ page isELIgnored="false"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>
</head>
<body>
<h1 style="color:green;text-align:center"> Doctor Registeration Page</h1>
<frm:form modelAttribute="DocVO">
     <table align="center" bgcolor="green">
        
          <tr>
              <td>Doctor Name</td>
              <td><frm:input type="text" path="dname"/></td>
         </tr>
          <tr>
              <td>Specialization</td>
              <td><frm:input type="text" path="specialization"/></td>
         </tr>
          <tr>
              <td>fee</td>
              <td><frm:input type="text" path="fee"/></td>
         </tr>
          <tr>
              <td>Qualification</td>
              <td><frm:input type="text" path="qlfy"/></td>
         </tr>
         <tr>
         <td><input type="submit" value="Register"></td>
         <td><input type="reset" value="Cancel"></td>
         </tr>
     </table>
</frm:form>
</body>
</html>