<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Player Information</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <h1>Player Information</h1>

  <c:if test="${not empty error}">
    <div class="alert">${error}</div>
  </c:if>

  <div class="form-box">
    <form method="post" action="${pageContext.request.contextPath}/player">
      <input type="hidden" name="action" value="add"/>
      <div class="form-row">
        <div class="form-group">
          <label>Player name</label>
          <input type="text" name="playerName" placeholder="Player name"/>
        </div>
        <div class="form-group">
          <label>Player age</label>
          <input type="text" name="playerAge" placeholder="Player age"/>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Index name</label>
          <select name="indexId" id="indexId" onchange="updateValueOptions()">
            <c:forEach var="idx" items="${indexers}">
              <option value="${idx.indexId}"
                      data-min="${idx.valueMin}"
                      data-max="${idx.valueMax}">
                ${idx.name}
              </option>
            </c:forEach>
          </select>
        </div>
        <div class="form-group">
          <label>Value</label>
          <select name="value" id="valueSelect"></select>
        </div>
      </div>
      <div class="form-actions">
        <button type="submit" class="btn-primary">Add</button>
      </div>
    </form>
  </div>

  <table>
    <thead>
      <tr>
        <th>Id</th>
        <th>Player name</th>
        <th>Player age</th>
        <th>Index name</th>
        <th>Value</th>
        <th>Action</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="pi" items="${players}">
        <tr>
          <td>${pi.id}</td>
          <td>${pi.playerName}</td>
          <td>${pi.playerAge}</td>
          <td>${pi.indexName}</td>
          <td>${pi.value}</td>
          <td class="actions">
            <a href="${pageContext.request.contextPath}/player?action=edit&id=${pi.id}"
               class="btn-edit" title="Edit">✏</a>
            <a href="${pageContext.request.contextPath}/player?action=delete&playerId=${pi.playerId}"
               onclick="return confirm('Xóa player này và toàn bộ chỉ số?')"
               class="btn-del" title="Delete">🗑</a>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty players}">
        <tr><td colspan="6" style="text-align:center;color:#999">Chưa có dữ liệu</td></tr>
      </c:if>
    </tbody>
  </table>

</div>

<script>
  function updateValueOptions() {
    var select = document.getElementById('indexId');
    var opt = select.options[select.selectedIndex];
    var min = parseFloat(opt.getAttribute('data-min'));
    var max = parseFloat(opt.getAttribute('data-max'));
    var valueSelect = document.getElementById('valueSelect');
    valueSelect.innerHTML = '';
    for (var v = min; v <= max; v++) {
      var o = document.createElement('option');
      o.value = v;
      o.text = v;
      valueSelect.appendChild(o);
    }
  }
  window.onload = function() {
    if (document.getElementById('indexId').options.length > 0) {
      updateValueOptions();
    }
  };
</script>
</body>
</html>