<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.SanPham"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!--nhung noi dung header.jsp-->
<jsp:include page="shared/header.jsp" />
<!--nhung noi dung nav.jsp-->
<jsp:include page="shared/nav.jsp" />
<section class="bg-body-secondary text-center">
    <div class="container">
        <h1 class="jumbotron-heading text-muted">Shoes Store</h1>
        <p class="lead text-muted mb-0">CHUYÊN CUNG CẤP GIÀY THỂ THAO SỐ 1 TẠI VIỆT NAM</p>
    </div>
</section>


<div class="container" id="main-content">
    <div class="row">       
        <div class="col-sm-12">
            <h4 class="alert alert-primary">Sản phẩm khuyến mãi</h4>
            <div class="row">   
                <%
                    ArrayList<SanPham> dsSanPham = (ArrayList<SanPham>)request.getAttribute("dsSanPham");
                    DecimalFormat fmt = new DecimalFormat("#,##0");
                    if (dsSanPham == null) {
                        out.println("<p class='text-danger'>Lỗi: Không lấy được dữ liệu từ database. Vui lòng kiểm tra kết nối database!</p>");
                    } else if (dsSanPham.isEmpty()) {
                        out.println("<p class='text-warning'>Không có sản phẩm khuyến mãi nào. Vui lòng kiểm tra dữ liệu trong database!</p>");
                    } else {
                        out.println("<!-- So luong san pham: " + dsSanPham.size() + " -->");
                        for(SanPham sp: dsSanPham)
                        {
                %>
                <div class="col-12 col-md-6 col-lg-4">
                    <div class="card mb-2">
                        <div class="card-header">
                            <%=sp.getTenSP() %>
                        </div>
                        <div class="card-body">
                            <img class="card-img" src="assets/images/products/<%=sp.getHinh() %>" alt="Card image cap">                         
                        </div>
                        <div class="card-footer">
                            <div class="row">
                                <div class="col">
                                    <p class="btn btn-danger btn-block"><%=fmt.format(sp.getDonGia()) %> đồng</p>
                                </div>
                                <div class="col">
                                    <a href="#" class="btn btn-success btn-block">Add to cart</a>
                                </div>
                            </div>
                        </div>
                    </div>              
                </div>
                <%
                        }
                    }
                %>
            </div>                       
        </div>

    </div>
</div><!-- /.container -->
<!--nhung noi dung footer.jsp-->
<jsp:include page="shared/footer.jsp" />   
