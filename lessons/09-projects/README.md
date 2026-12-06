# HealingZoo · 설계

HealingZoo의 MVC 소스와 UML 메모를 보며 화면·서비스가 연결되는 흐름을 읽습니다.

**연습**　대표 화면 하나를 골라 관련 URL, 컨트롤러, 화면 파일을 메모하세요.

## 개념과 복습 순서

- HealingZoo는 기능별로 Controller, 서비스, 매퍼, JSP가 나뉜 MVC 예제로 읽을 수 있습니다.
- 화면 이름이나 링크를 먼저 고른 뒤 같은 경로를 Controller에서 찾고, DB를 사용하는 경우 매퍼 SQL과 대조하세요.
- 버전 비교 시 같은 파일명이 있어도 폴더 범위가 다릅니다. 요청 URL과 화면 파일이 실제로 연결되는지 각 스냅샷 안에서 확인하세요.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [board-mapper.xml L3](02-healingzoo-final/src/main/resources/mappers/board-mapper.xml#L3) · 매퍼의 namespace와 쿼리 id를 찾아 Java 쪽 호출 위치와 비교하세요. JSP에 들어간 값까지 추적하면 SQL 결과가 화면으로 가는 흐름을 확인할 수 있습니다.
