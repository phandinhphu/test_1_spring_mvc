<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Tìm kiếm 1</title>
<style type="text/css">
	.form-group {
		margin-bottom: 8px;
	}
	
	.form-label {
		margin-right: 8px;
	}
	
	.table {
		border: 1px solid #ccc;
		padding: 5px;
	}
	
	th {
		border: 1px solid #ccc;
		padding: 6px;
	}
	
	td {
		border: 1px solid #ccc;
		padding: 6px;
	}
</style>
</head>
<body>
	<form method="get"
		action="${pageContext.request.contextPath}/student/form-1" style="margin-bottom: 5px;">
		<div class="card">
			<h4>Thông tin tìm kiếm</h4>

			<div class="form-group">
				<label class="form-label" for="SoCMND">Số CMND</label> <input
					type="text" class="form-control" name="soCMND" id="SoCMND" />
			</div>
			<div class="form-group">
				<label class="form-label" for="HoTen">Họ và Tên</label> <input
					type="text" class="form-control" name="hoTen" id="HoTen" />
			</div>
			<div class="form-group">
				<label class="form-label" for="Email">Email</label> <input
					type="email" class="form-control" name="email" id="Email" />
			</div>
			<div class="form-group">
				<label class="form-label" for="Phone">Số điện thoại</label> <input
					type="tel" class="form-control" name="soDT" id="Phone" />
			</div>
			<div class="form-group">
				<label class="form-label" for="DiaChi">Địa chỉ</label> <input
					type="text" class="form-control" name="diaChi" id="DiaChi" />
			</div>
		</div>

		<div>
			<button type="submit">Tìm</button>
			<a href="${pageContext.request.contextPath}/student/form-1" >Hủy</a>
		</div>
	</form>

	<table class="table table-hover">
		<thead>
			<tr>
				<th>Số CMND</th>
				<th>Họ tên</th>
				<th>Email</th>
				<th>Số điện thoại</th>
				<th>Địa chỉ</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="s" items="${sinhviens}">
				<tr>
					<td><c:out value="${s.soCMND}" /></td>
					<td><c:out value="${s.hoTen}" /></td>
					<td><c:out value="${s.email}" /></td>
					<td><c:out value="${s.soDT}" /></td>
					<td><c:out value="${s.diaChi}" /></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>