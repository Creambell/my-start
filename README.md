# D-001 웹 개발 복습

D-001에서 공부한 코드와 메모를 01번부터 10번까지 다시 읽을 수 있는 학습 자료입니다. Oracle SQL은 파일의 수업 번호를 기준으로, Spring Boot는 작업 폴더와 ZIP에 남은 프로젝트별로 정리했습니다.

## 다운로드하고 시작하기

1. GitHub 저장소의 **Code → Download ZIP**을 누릅니다.
2. 다운로드한 ZIP 전체를 **압축 풀기** 합니다.
3. 압축을 푼 폴더에서 **START.html**을 더블클릭합니다.
4. 왼쪽에서 01번 장을 선택합니다. **다음 자료**, **다음 장**으로 진행하거나, 현재 장에서 파일명과 본문을 검색합니다.

코드와 메모를 읽는 데는 별도 설치나 개발 서버가 필요 없습니다. 개별 파일은 뷰어에서 다운로드하거나 `lessons/` 폴더에서 열 수 있습니다.

## START.html이 서버 없이 열리는 이유

`START.html`을 더블클릭하면 브라우저가 압축을 푼 폴더의 파일을 `file://` 주소로 엽니다. 화면에 필요한 스타일은 HTML 안에 있고, JavaScript는 같은 폴더의 상대 경로에서 읽습니다.

| 파일 | 역할 |
| --- | --- |
| `START.html` | 학습 화면의 구조와 스타일을 정의하고, 아래 스크립트를 순서대로 불러옵니다. |
| `study-data.js` | 코드·기존 주석·메모 본문을 JavaScript 데이터로 묶어 `window.STUDY`에 담습니다. |
| `study-guide.js` | 장별 개념 정리와 대표 예제의 줄별 보충 설명을 담습니다. |
| `study.js` | 앞의 데이터를 읽어 장 이동, 검색, 대표 예제 선택, 코드 표시를 처리합니다. |
| `lessons/` | 실제 파일 사본과 각 장의 README가 들어 있습니다. 뷰어의 **파일 사본 다운로드**도 이 폴더를 참조합니다. |

브라우저는 `defer`가 붙은 일반 스크립트를 문서에 적힌 순서대로 실행합니다. 먼저 코드 데이터와 설명 데이터가 준비되고, 이어서 `study.js`가 이를 화면에 표시합니다. 개별 코드 파일을 `fetch()`로 읽거나 서버에서 API 응답을 받아오는 단계가 없어서, ZIP 전체를 풀고 파일의 상대 위치를 유지하면 로컬에서 열 수 있습니다. `START.html`만 따로 복사하면 스크립트를 찾을 수 없습니다.

소스 본문은 화면에 텍스트로 표시합니다. 뷰어를 열어도 Java, Spring Boot, Oracle SQL 예제가 실행되는 것은 아닙니다. 각 프로젝트를 직접 실행하려면 아래의 개발 환경 안내를 참고하세요.

## 기존 주석과 추가 설명 읽기

각 장의 **개념과 복습 순서**를 읽은 뒤 **보충 설명이 있는 대표 예제**를 선택하세요. **코드와 기존 주석**에는 수록된 학습용 사본의 본문이 그대로 표시됩니다. **추가 설명**에는 해당 줄의 역할과 확인할 내용을 따로 적었습니다. 예를 들어 Oracle의 GROUP BY 예제에서는 기존 주석을 읽으면서 HAVING의 동작과 연습 중 남은 문법 오류를 함께 확인할 수 있습니다.

## 공부 순서

| 순서 | 장 | 따라 해 볼 것 |
| --- | --- | --- |
| 01 | [HTML · CSS](lessons/01-html-css/) | 입력 폼에 필드를 하나 만들고 선택자와 레이아웃을 바꿉니다. |
| 02 | [JavaScript · DOM · Ajax](lessons/02-js-ajax/) | 클릭 이벤트에서 입력을 읽고 결과를 DOM에 표시합니다. |
| 03 | [Java 기초](lessons/03-java/) | 배열과 컬렉션으로 같은 목록을 만들고 차이를 비교합니다. |
| 04 | [Oracle SQL · JDBC](lessons/04-oracle-jdbc/) | SELECT → 함수 → GROUP BY → JOIN → 서브쿼리 → DDL·DML → PL/SQL → JDBC 순서로 따라갑니다. |
| 05 | [Servlet · JSP](lessons/05-servlet-jsp/) | 폼이 보낸 요청을 처리하는 Servlet과 JSP를 찾습니다. |
| 06 | [MyBatis · Spring MVC](lessons/06-mybatis-spring/) | Controller부터 서비스와 매퍼 XML을 거쳐 화면으로 돌아오는 흐름을 추적합니다. |
| 07 | [Spring Boot](lessons/07-spring-boot/) | 게시판 조회를 프로젝트별로 비교하고 첨부파일·인터셉터가 붙는 위치를 확인합니다. |
| 08 | [React](lessons/08-react/) | App과 컴포넌트 파일을 읽고 props를 바꿔 봅니다. |
| 09 | [HealingZoo · 설계](lessons/09-projects/) | 프로젝트에서 화면 하나를 골라 URL, 컨트롤러, 뷰를 찾아봅니다. |
| 10 | [시험 · 복습](lessons/10-review/) | 원래 평가 메모를 열고 어려웠던 문제를 다시 풉니다. |

## Oracle SQL에서 먼저 볼 파일

- [01 SELECT](lessons/04-oracle-jdbc/sql-lessons/1_DQL.sql)
- [02 함수](lessons/04-oracle-jdbc/sql-lessons/2_함수.sql)
- [03 GROUP BY와 HAVING](lessons/04-oracle-jdbc/sql-lessons/3_GROUP_BY_HAVING.sql)
- [04 JOIN](lessons/04-oracle-jdbc/sql-lessons/4_JOIN.sql)
- [05 서브쿼리](lessons/04-oracle-jdbc/sql-lessons/5_SUBQUERY.sql)
- [실습과 답안](lessons/04-oracle-jdbc/sql-exercises/)

조회 예제는 Oracle SQL Developer의 연습용 스키마에서 한 문장씩 실행합니다. 테이블 생성·수정·삭제 및 시스템 스크립트는 권한과 대상 스키마를 확인한 뒤 필요한 부분을 골라 연습합니다.

## Spring Boot를 비교하는 방법

[07장 README](lessons/07-spring-boot/)에 원래 폴더 및 ZIP 이름과 정리된 스냅샷 경로를 적었습니다. 번호는 읽기 순서입니다. 폴더가 실제로 작성된 순서와 최신 버전은 확인되지 않았습니다.

1. 프로젝트 하나의 `build.gradle`에서 Spring Boot 버전, Java 설정, 의존성을 확인합니다.
2. `src/main`의 Application 클래스와 Controller에서 진입점 및 요청 경로를 찾습니다.
3. 같은 기능의 Service, Mapper·Repository, 화면 템플릿을 따라갑니다.
4. 다른 스냅샷에서 같은 기능을 찾아 어떤 부분이 달라졌는지 비교합니다.

### 개발 환경에서 실행해 보고 싶을 때

프로젝트 폴더 하나를 IDE에서 엽니다. 해당 프로젝트의 `build.gradle` 기준에 맞는 JDK와 Gradle을 사용합니다. DB가 필요한 예제는 연습용 Oracle 스키마를 만들고, 프로젝트가 기대하는 데이터소스·메일·외부 API 등의 설정을 로컬에 직접 채워야 합니다. 필요한 경우 원본 D-001의 설정 구조를 참고합니다. 환경에 맞춰 준비한 뒤 Windows에서는 프로젝트의 `gradlew.bat bootRun`을 사용할 수 있습니다. 프로젝트별 실행은 검증하지 않았습니다.

## 수록 범위

수업의 텍스트 메모, SQL, 웹 예제, Java 및 프로젝트 소스를 중심으로 묶었습니다. 복습용 사본에는 로컬 설정 파일과 일부 계정·연락처로 보이는 구문을 제외하거나 가렸습니다. IDE 캐시, 저장소 이력, 의존성 폴더, 원본 PDF·발표 자료는 바탕화면 D-001에 있습니다. 자료마다 원래 이름과 경로를 뷰어에 표시합니다.
