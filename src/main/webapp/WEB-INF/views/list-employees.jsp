<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<link rel="stylesheet" href="styles.css">

<div class="container">
    <h2>Danh sách nhân viên</h2>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Tên nhân viên</th>
            <th>Lương ($)</th>
            <th>Xếp loại</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="e" items="${employees}">
            <tr class="<c:if test='${e.salary > 1000}'>high-salary</c:if>">

                <td>${e.id}</td>
                <td>${e.name}</td>

                <!-- Định dạng số -->
                <td>${String.format('%.2f', e.salary)}</td>

                <!-- c:choose để đánh giá xếp loại -->
                <c:choose>
                    <c:when test="${e.salary > 1000}">
                        <td>Giỏi</td>
                    </c:when>
                    <c:otherwise>
                        <td>Khá</td>
                    </c:otherwise>
                </c:choose>

            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
