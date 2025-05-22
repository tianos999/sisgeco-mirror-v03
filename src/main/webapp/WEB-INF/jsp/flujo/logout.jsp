<%@ page session="false"%>
<%
    HttpSession session2 = request.getSession(false);
    if (session2 != null) {
        session2.invalidate();
    }
%>
<% response.sendRedirect("login.htm");%>
