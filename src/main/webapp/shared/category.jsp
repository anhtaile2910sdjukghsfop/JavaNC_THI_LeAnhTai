<%@page import="java.util.ArrayList"%>
<%@page import="model.TheLoai"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div class="card mb-3">
    <h3 class="card-header">Category</h3>  
        <div class="list-group">
            <%
                ArrayList<TheLoai> dsTheLoai = (ArrayList<TheLoai>)request.getAttribute("dsTheLoai");
                Integer maLoaiHienTai = (Integer)request.getAttribute("maLoaiHienTai");
                if (dsTheLoai != null) {
                    for(TheLoai tl: dsTheLoai)
                    {
                        String activeClass = (maLoaiHienTai != null && tl.getMaLoai() == maLoaiHienTai) ? "active" : "";
            %>
            <a href="san-pham?maloai=<%=tl.getMaLoai() %>" class="list-group-item list-group-item-action <%=activeClass%>">
                <i class="bi bi-arrow-right-circle"></i> <%=tl.getTenLoai() %>
            </a>
            <%
                    }
                }
            %>
       </div>
</div>
