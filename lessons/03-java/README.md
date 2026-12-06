# Java 기초

변수·연산자 → 제어문 → 배열 → 객체·상속 → 예외·컬렉션 순서로 봅니다.

**연습**　기존 클래스를 읽고 같은 기능을 작은 클래스로 다시 작성해 보세요.

## 개념과 복습 순서

- main은 실행 진입점입니다. 변수는 값을 담고, 메서드는 동작을 묶으며, 클래스는 데이터와 동작의 구조를 정의합니다.
- Run → Menu → Controller → VO 순으로 엽니다. 부모 타입의 변수와 실제 생성된 자식 객체의 타입을 각각 표시해 보세요.
- 배열은 생성 시 길이가 고정됩니다. 컬렉션을 다시 볼 때 List는 순서, Set은 중복 기준, Map은 키와 값의 관계를 확인하세요.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [LibraryController.java L10](%EC%82%AC%EC%9A%A9%EC%98%88%EC%8B%9C/%EC%8B%A4%EC%8A%B5%EB%AC%B8%EC%A0%9C%EB%93%A4/chap01_poly/controller/LibraryController.java#L10) · 배열의 요소 타입은 Book이므로 CookBook과 AniBook 객체를 함께 담을 수 있습니다. 공통 속성과 하위 클래스에만 있는 속성을 구분해 보세요.
- [AniBook.java L9](%EC%82%AC%EC%9A%A9%EC%98%88%EC%8B%9C/%EC%8B%A4%EC%8A%B5%EB%AC%B8%EC%A0%9C%EB%93%A4/chap01_poly/model/vo/AniBook.java#L9) · super는 상위 Book 생성자에 공통 정보를 넘깁니다. 하위 생성자에서만 초기화하는 값이 무엇인지 찾아보세요.
