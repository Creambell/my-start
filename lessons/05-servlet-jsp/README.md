# Servlet · JSP

Servlet 요청 처리 → JSP 화면 → EL·JSTL → 미니 프로젝트.

**연습**　폼이 보내는 URL을 찾아 Servlet과 JSP를 순서대로 읽으세요.

## 개념과 복습 순서

- 브라우저가 HTTP 요청을 보내면 Servlet이 요청 파라미터를 읽습니다. JSP는 서버에서 실행되어 브라우저로 전달할 HTML을 만들 수 있습니다.
- 폼의 action·method → Servlet 매핑과 doGet/doPost → request attribute → JSP의 EL 표현식 순서로 연결해 보세요.
- getParameter는 단일 값을, getParameterValues는 같은 이름으로 들어온 여러 값을 받는 데 씁니다.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [TestServlet1.java L17](%EC%82%AC%EC%9A%A9%EC%98%88%EC%8B%9C/5_Servlet_workspace/1_Servlet/src/main/java/com/kh/servlet/TestServlet1.java#L17) · 기존 주석에서 말하는 value는 이름이 name인 요청 파라미터의 값입니다. 여러 체크박스가 같은 이름이라면 아래 getParameterValues("food")와 비교하세요.
