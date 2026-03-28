<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Edit Player</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <h1>Edit Player</h1>

  <c:if test="${not empty error}">
    <div class="alert">${error}</div>
  </c:if>

  <div class="form-box">
    <form method="post" action="${pageContext.request.contextPath}/player">
      <input type="hidden" name="action" value="update"/>
      <input type="hidden" name="id"     value="${editItem.id}"/>
      <div class="form-row">
        <div class="form-group">
          <label>Player name</label>
          <input type="text" name="playerName" value="${editItem.playerName}"/>
        </div>
        <div class="form-group">
          <label>Player age</label>
          <input type="text" name="playerAge" value="${editItem.playerAge}"/>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Index name</label>
          <select name="indexId">
            <c:forEach var="idx" items="${indexers}">
              <option value="${idx.indexId}"
                <c:if test="${idx.indexId == editItem.indexId}">selected</c:if>>
                ${idx.name}
              </option>
            </c:forEach>
          </select>
        </div>
        <div class="form-group">
          <label>Value</label>
          <input type="text" name="value" value="${editItem.value}"/>
        </div>
      </div>
      <div class="form-actions">
        <button type="submit" class="btn-primary">Update</button>
        <a href="${pageContext.request.contextPath}/player" class="btn-cancel">Cancel</a>
      </div>
    </form>
  </div>
</div>
</body>
</html>