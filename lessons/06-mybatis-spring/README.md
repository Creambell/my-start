# MyBatis · Spring MVC

매퍼 XML과 동적 SQL → Controller → 서비스 → 매퍼 → 뷰.

**연습**　하나의 요청을 골라 URL부터 SQL과 결과 화면까지 추적하세요.

## 개념과 복습 순서

- Controller는 요청 파라미터와 응답을 다루고 Service는 기능 흐름을 조합합니다. MyBatis 매퍼는 Java 쪽 호출과 SQL을 연결합니다.
- 목록 기능 하나를 골라 Controller 메서드 → Service → 매퍼 인터페이스 → XML의 namespace와 id → 화면으로 읽으세요.
- 모델에 넣는 키와 화면이 읽는 키가 같은지 확인하세요. 동적 SQL은 파라미터가 비었을 때와 있을 때 생성되는 조건을 비교하세요.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [BoardController.java L36](spring-mvc/src/main/java/com/kh/spring/board/controller/BoardController.java#L36) · 클래스의 매핑 메서드를 기준으로 요청 주소를 찾으세요. 모델에 데이터가 담기는 키와 메서드가 반환하는 뷰 이름은 서로 다른 역할을 합니다.
