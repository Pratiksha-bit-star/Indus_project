<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <% String context = request.getContextPath();%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<link href="<%= context%>/css/style.default.css" rel="stylesheet">
<title>Access Denied</title>
</head>
<body>
   <header>
        <div class="headerwrapper">
                <div class="header-left">
                    <div class="pull-right">
                        <a href="#" class="menu-collapse">
                           <i class="fa fa-bars"></i>
                        </a>
                    </div>
                </div><!-- header-left -->
        </div><!-- headerwrapper -->
   </header>     
           <section>
                       <div class="mainwrapper">
                         <div class="leftpanel">
                           <div class="media profile-left">
                           </div>
                         </div>
                    
                           
                             <div class="mainpanel">
                    <h4 class="pageHeader">Access Denied !</h4>
                    You do not have permission to access this page. <a href="login">Click here</a> to navigate to login page.
                    </div>
                    </div>
                    </section>      
</body>
</html>