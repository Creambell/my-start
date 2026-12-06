window.STUDY_GUIDES = {
  "01-html-css": {
    "details": [
      "HTML은 입력 요소와 문서 구조를 정의하고 CSS는 표시 방식을 설정합니다. 폼에서는 name이 전송할 필드 이름이고 id는 label 연결과 스타일·스크립트 선택에 씁니다.",
      "form의 action과 method를 찾고, 각 input의 type·name을 읽은 뒤 CSS 선택자가 어떤 요소에 적용되는지 확인하세요.",
      "같은 요소에 스타일이 여러 개 적용되면 개발자 도구에서 최종 적용된 선언과 덮인 선언을 비교하세요."
    ],
    "annotations": {
      "lessons/01-html-css/사용예시/4_Front_workspace/1_HTML/src/main/webapp/7_폼관련.html": [
        {
          "line": 18,
          "text": "action은 제출이 향할 경로입니다. 입력 요소의 name을 찾아 브라우저가 전송할 키와 값을 적어 보세요."
        }
      ]
    }
  },
  "02-js-ajax": {
    "details": [
      "DOM은 브라우저가 HTML을 읽어 만든 요소 트리입니다. 이벤트 핸들러는 클릭·입력 같은 이벤트가 발생할 때 실행됩니다.",
      "요소 선택 → 핸들러 등록 → 입력 읽기 → 결과 표시 순서로 추적하세요. Ajax에서는 요청 주소와 전송값, 응답 형식, 성공·실패 처리를 따로 메모하세요.",
      "클릭 직후 실행되는 코드와 응답을 받은 후 실행되는 코드를 분리해 생각하면 비동기 흐름을 이해하기 쉽습니다."
    ],
    "annotations": {
      "lessons/02-js-ajax/사용예시/4_Front_workspace/3_javascript/src/main/webapp/views/09_Event.html": [
        {
          "line": 24,
          "text": "기존 주석의 ‘제거’는 onclick 프로퍼티에 등록된 핸들러를 비우는 동작입니다. addEventListener로 등록한 핸들러는 같은 함수 참조를 removeEventListener에 넘겨 제거합니다."
        }
      ]
    }
  },
  "03-java": {
    "details": [
      "main은 실행 진입점입니다. 변수는 값을 담고, 메서드는 동작을 묶으며, 클래스는 데이터와 동작의 구조를 정의합니다.",
      "Run → Menu → Controller → VO 순으로 엽니다. 부모 타입의 변수와 실제 생성된 자식 객체의 타입을 각각 표시해 보세요.",
      "배열은 생성 시 길이가 고정됩니다. 컬렉션을 다시 볼 때 List는 순서, Set은 중복 기준, Map은 키와 값의 관계를 확인하세요."
    ],
    "annotations": {
      "lessons/03-java/사용예시/실습문제들/chap01_poly/controller/LibraryController.java": [
        {
          "line": 10,
          "text": "배열의 요소 타입은 Book이므로 CookBook과 AniBook 객체를 함께 담을 수 있습니다. 공통 속성과 하위 클래스에만 있는 속성을 구분해 보세요."
        }
      ],
      "lessons/03-java/사용예시/실습문제들/chap01_poly/model/vo/AniBook.java": [
        {
          "line": 9,
          "text": "super는 상위 Book 생성자에 공통 정보를 넘깁니다. 하위 생성자에서만 초기화하는 값이 무엇인지 찾아보세요."
        }
      ]
    }
  },
  "04-oracle-jdbc": {
    "details": [
      "SELECT는 결과 열을 정하고 WHERE는 개별 행을 거릅니다. GROUP BY는 행을 묶고 HAVING은 집계한 그룹을 거릅니다.",
      "SELECT → 함수 → 집계 → JOIN → 서브쿼리 순서로 결과를 예측한 뒤, 연습용 스키마에서 한 문장씩 실행하세요.",
      "JDBC에서는 SQL과 바인딩 값, 반환 행을 Java 객체에 넣는 위치를 찾아보세요. DDL·DML은 조회문과 분리해 연습하세요."
    ],
    "annotations": {
      "lessons/04-oracle-jdbc/sql-lessons/1_DQL.sql": [
        {
          "line": 4,
          "text": "SELECT에 나열한 항목이 결과 열이 됩니다. 같은 FROM을 유지하면서 열 목록을 바꿔 결과를 비교하세요."
        }
      ],
      "lessons/04-oracle-jdbc/sql-lessons/3_GROUP_BY_HAVING.sql": [
        {
          "line": 44,
          "text": "기존 주석의 요지는 집계가 끝난 뒤 평균으로 그룹을 거른다는 것입니다. 이 예제는 부서별 평균이 3,000,000 이상인 부서만 남깁니다."
        },
        {
          "line": 24,
          "text": "이 실습 줄에는 문법 오류가 남아 있습니다. 직급별 보너스 값이 있는 사람 수를 세려면 SELECT JOB_CODE, COUNT(BONUS) FROM EMPLOYEE GROUP BY JOB_CODE; 로 비교해 보세요. COUNT(열)은 NULL을 세지 않습니다."
        }
      ],
      "lessons/04-oracle-jdbc/sql-lessons/4_JOIN.sql": [
        {
          "line": 25,
          "text": "EMPLOYEE.DEPT_CODE와 DEPARTMENT.DEPT_ID가 같은 행이 연결됩니다. 부서 정보가 없는 사원도 필요하다면 LEFT JOIN에서 어떤 열이 NULL이 되는지 예측해 보세요."
        }
      ]
    }
  },
  "05-servlet-jsp": {
    "details": [
      "브라우저가 HTTP 요청을 보내면 Servlet이 요청 파라미터를 읽습니다. JSP는 서버에서 실행되어 브라우저로 전달할 HTML을 만들 수 있습니다.",
      "폼의 action·method → Servlet 매핑과 doGet/doPost → request attribute → JSP의 EL 표현식 순서로 연결해 보세요.",
      "getParameter는 단일 값을, getParameterValues는 같은 이름으로 들어온 여러 값을 받는 데 씁니다."
    ],
    "annotations": {
      "lessons/05-servlet-jsp/사용예시/5_Servlet_workspace/1_Servlet/src/main/java/com/kh/servlet/TestServlet1.java": [
        {
          "line": 17,
          "text": "기존 주석에서 말하는 value는 이름이 name인 요청 파라미터의 값입니다. 여러 체크박스가 같은 이름이라면 아래 getParameterValues(\"food\")와 비교하세요."
        }
      ]
    }
  },
  "06-mybatis-spring": {
    "details": [
      "Controller는 요청 파라미터와 응답을 다루고 Service는 기능 흐름을 조합합니다. MyBatis 매퍼는 Java 쪽 호출과 SQL을 연결합니다.",
      "목록 기능 하나를 골라 Controller 메서드 → Service → 매퍼 인터페이스 → XML의 namespace와 id → 화면으로 읽으세요.",
      "모델에 넣는 키와 화면이 읽는 키가 같은지 확인하세요. 동적 SQL은 파라미터가 비었을 때와 있을 때 생성되는 조건을 비교하세요."
    ],
    "annotations": {
      "lessons/06-mybatis-spring/spring-mvc/src/main/java/com/kh/spring/board/controller/BoardController.java": [
        {
          "line": 36,
          "text": "클래스의 매핑 메서드를 기준으로 요청 주소를 찾으세요. 모델에 데이터가 담기는 키와 메서드가 반환하는 뷰 이름은 서로 다른 역할을 합니다."
        }
      ]
    }
  },
  "07-spring-boot": {
    "details": [
      "Spring Boot의 Application 클래스는 앱을 시작합니다. build.gradle은 Java 및 의존성 구성을 확인하는 출발점입니다.",
      "01-workspace에서 게시판 목록 요청을 먼저 따라간 뒤 같은 Controller를 다른 스냅샷에서 찾아보세요. 비교 항목은 URL, 입력, 서비스 호출, 모델 키, 뷰 이름입니다.",
      "한 스냅샷 안에서 Controller·Service·Mapper·템플릿을 연결하세요. 서로 다른 스냅샷의 파일을 섞으면 메서드와 템플릿 구성이 맞지 않을 수 있습니다."
    ],
    "annotations": {
      "lessons/07-spring-boot/01-workspace/src/main/java/com/kh/spring/board/controller/BoardController.java": [
        {
          "line": 36,
          "text": "기존 주석의 ‘view이동 + 데이터 이동’은 boardList라는 뷰 이름 반환과 list·pi·loc 모델 데이터 전달을 가리킵니다. 요청의 page 기본값 1에서 서비스 호출까지 따라가 보세요."
        },
        {
          "line": 82,
          "text": "bId와 page를 요청 파라미터에서 받아 상세 조회를 시작합니다. 서비스에서 받은 Board가 모델 속성 b로 화면에 전달되는 지점을 찾아보세요."
        }
      ],
      "lessons/07-spring-boot/01-workspace/src/main/resources/mappers/board-mapper.xml": [
        {
          "line": 14,
          "text": "namespace는 매퍼 인터페이스를, select의 id는 호출할 메서드를 연결합니다. resultType으로 지정한 Board에 결과가 매핑되는 흐름을 함께 보세요."
        }
      ]
    }
  },
  "08-react": {
    "details": [
      "React 컴포넌트는 UI를 구성하는 단위입니다. JSX는 JavaScript에서 UI 구조를 표현하는 문법이며, 중괄호 안에 표현식을 쓸 수 있습니다.",
      "src/index.js에서 App이 올라가는 위치를 찾고, App.js의 import와 JSX를 읽은 뒤 하위 컴포넌트를 엽니다.",
      "부모가 값을 넘기는 곳과 자식이 props를 읽는 곳을 짝지어 표시하세요. 상태 변경을 연습할 때는 화면이 무엇을 다시 보여주는지 확인하세요."
    ],
    "annotations": {
      "lessons/08-react/component-test/src/App.js": [
        {
          "line": 1,
          "text": "App이 파일에서 가져온 값을 JSX의 어디에 배치하는지 찾으세요. 컴포넌트 정의, import, 화면에 표시하는 표현식은 각기 다른 위치에 있을 수 있습니다."
        }
      ]
    }
  },
  "09-projects": {
    "details": [
      "HealingZoo는 기능별로 Controller, 서비스, 매퍼, JSP가 나뉜 MVC 예제로 읽을 수 있습니다.",
      "화면 이름이나 링크를 먼저 고른 뒤 같은 경로를 Controller에서 찾고, DB를 사용하는 경우 매퍼 SQL과 대조하세요.",
      "버전 비교 시 같은 파일명이 있어도 폴더 범위가 다릅니다. 요청 URL과 화면 파일이 실제로 연결되는지 각 스냅샷 안에서 확인하세요."
    ],
    "annotations": {
      "lessons/09-projects/02-healingzoo-final/src/main/resources/mappers/board-mapper.xml": [
        {
          "line": 3,
          "text": "매퍼의 namespace와 쿼리 id를 찾아 Java 쪽 호출 위치와 비교하세요. JSP에 들어간 값까지 추적하면 SQL 결과가 화면으로 가는 흐름을 확인할 수 있습니다."
        }
      ]
    }
  },
  "10-review": {
    "details": [
      "시험 메모에는 당시의 풀이와 실수가 함께 남아 있습니다. 문제의 입력, 필요한 출력, 내가 사용한 조건을 먼저 적으세요.",
      "메모를 보고 풀이를 가린 상태에서 다시 작성한 뒤 결과와 중간 단계를 원래 기록과 비교하세요.",
      "SQL은 행 수·NULL·정렬, Java는 빈 입력·중복·경계 조건까지 확인하고 막힌 개념을 해당 장에서 복습하세요."
    ],
    "annotations": {
      "lessons/10-review/메모/테스트/05-09 오라클 시험 고침.txt": [
        {
          "line": null,
          "text": "원래 풀이의 SELECT·FROM·WHERE를 먼저 표시하고, 부서나 직급 단위의 집계가 필요한 문제에서는 GROUP BY가 결과의 행 단위를 어떻게 바꾸는지 표시해 보세요."
        }
      ]
    }
  }
};
