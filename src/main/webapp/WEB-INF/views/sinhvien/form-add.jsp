<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm Sinh Viên</title>
<style type="text/css">
.form-group {
	margin-bottom: 8px;
}

.form-label {
	margin-right: 8px;
}

.alert {
	color: red;
}
</style>
</head>
<body>
	<form method="post"
		action="${pageContext.request.contextPath}/student/save">
		<div class="card">
			<h4>Thông tin cơ bản</h4>

			<c:if test="${not empty error}">
				<div class="alert alert-danger alert-dismissible fade show"
					role="alert">
					<strong>Lỗi!</strong>
					${error}
				</div>
			</c:if>
			
			<c:if test="${not empty success}">
				<div class="alert alert-danger alert-dismissible fade show"
					role="alert">
					<strong>Thông báo!</strong>
					${success}
				</div>
			</c:if>

			<div class="form-group">
				<label class="form-label" for="SoCMND">Số CMND</label> <input
					type="text" class="form-control" name="soCMND" id="SoCMND" required />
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

		<div class="card">
			<h4>Thông tin tốt nghiệp</h4>

			<div class="form-group">
				<label class="form-label">Trường</label> <select class="form-select"
					name="maTruong" required>
					<option value="">-- Chọn trường --</option>
					<c:forEach var="truong" items="${truongs}">
						<option value="${truong.maTruong}">${truong.tenTruong}</option>
					</c:forEach>
				</select>
			</div>

			<div class="form-group">
				<label class="form-label">Ngành</label> <select class="form-select"
					name="maNganh" required>
					<option value="">-- Chọn ngành --</option>
					<c:forEach var="nganh" items="${nganhs}">
						<option value="${nganh.maNganh}">${nganh.tenNganh}</option>
					</c:forEach>
				</select>
			</div>

			<div class="form-group">
				<label class="form-label" for="HeTN">Hệ tốt nhiệp</label> <input
					type="number" class="form-control" name="heTN" id="HeTN" />
			</div>
			<div class="form-group">
				<label class="form-label" for="NgayTN">Ngày tốt nghiệp</label> <input
					type="date" class="form-control" name="ngayTN" id="NgayTN" />
			</div>
			<div class="form-group">
				<label class="form-label" for="LoaiTN">Loại tốt nghiệp</label> <input
					type="text" class="form-control" name="loaiTN" id="LoaiTN" />
			</div>
		</div>

		<div>
			<button type="submit">Submit</button>
		</div>
	</form>
</body>
</html>