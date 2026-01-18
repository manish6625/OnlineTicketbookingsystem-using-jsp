<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.codegnan.model.Booking" %>
<%
Booking booking = (Booking) request.getAttribute("booking");
%>
<!DOCTYPE html>
<html>
<head>
<title>Edit Applicant</title>
<style>
body{
   background:linear-gradient(120deg,#ffb347,#ffcc33);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.box{
   background:#fff;
   padding:35px;
   width:360px;
   border-radius:15px;
   box-shadow:0 20px 40px rgba(0,0,0,.25);
   border-top:6px solid #ef6c00;
}
h1{
   text-align:center;
   color:#ef6c00;
}
input{
   width:100%;
   padding:10px;
   margin:8px 0;
   border-radius:6px;
   border:1px solid #ccc;
}
button{
   width:100%;
   padding:10px;
   margin-top:15px;
   background:#ef6c00;
   color:white;
   border:none;
   border-radius:6px;
   font-size:16px;
   cursor:pointer;
   transition:.3s;
}
button:hover{
   background:#e65100;
   transform:scale(1.05);
}
a{
   display:block;
   text-align:center;
   margin-top:15px;
   text-decoration:none;
   color:#ef6c00;
}
</style>
</head>
<body>
<div class="box">
<h1>Edit Applicant</h1>
<form action="edit-applicant" method="post">
   <!-- ID -->
   <input type="text" name="eventid"
          value="<%=booking.getEventid()%>" required>
   <!-- NAME -->
   <input type="text" name="name"
          value="<%=booking.getTitle()%>" required>
   <!-- AGE -->
   <input type="text" name="destination"
          value="<%=booking.getDestination()%>" required>
   <!-- COURSE -->
   <input type="text" name="datetime"
          value="<%=booking.getStatus()%>" required>
   <button>Update Applicant</button>
</form>
<a href="bookings">← Back</a>
</div>
</body>
</html>