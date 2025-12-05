<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page session="true"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Login</title>
<link rel="stylesheet" type="text/css" href="css/generic.css" />
<script type="text/javascript" src="js/jquery-1.4.4.js"></script>

</head>
<body id="exampleBody">

<div class="className">
<a href="#" class="logo"> <img src="images/logo.png"/></a>
<div class="classNamein">
	<h3 class="ihpad-idmin">LMS Login</h3>
<div class="logindiv">
<c:if test="${param.error != null}"> 
<p>Invalid username / password</p>
</c:if>
<c:url var="loginUrl" value="/login"/> 
<form action="${loginUrl}" method="post">
	<p><label for="username">User:</label></p>
	<input type="text" id="username" name="username"class="login" placeholder="Username"/> <br> 

	<p><label for="password">Password:</label></p>
	<input type="password" id="password" name="password"class="passowrd" placeholder="Password">

  <input type="submit" class="btn-login" value="Login" style="cursor: pointer;" /> 
	
	<input type="hidden" name="${_csrf.parameterName}"
				value="${_csrf.token}" />
</form>
	</div>
	</div>
<!----------------------------------------footer----------------------------------------------->
		<div class="footer-login">
			&copy; 2022-2023 Indus Health Plus Pvt. Ltd. 
		</div>
</div>


<script type="text/javascript" charset="UTF-8">
$(document).ready(function(){					   
	$(window).resize(function(){
		$('.className').css({
			position:'absolute',
			left: ($(window).width() - $('.className').outerWidth())/2,
			top: ($(window).height() - $('.className').outerHeight())/2
		});		
	});
	// To initially run the function:
	$(window).resize();
	
	$('#j_username').keyup(function(){
        this.value = this.value.toLowerCase();
	});
});
</script>
</body>
</html>