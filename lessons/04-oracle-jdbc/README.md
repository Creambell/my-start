# Oracle SQL · JDBC

SELECT → 함수 → GROUP BY → JOIN → 서브쿼리 → DDL·DML → 뷰·시퀀스 → PL/SQL → JDBC.

**연습**　연습용 스키마에서 조회 쿼리를 먼저 실행한 뒤 JOIN 조건을 바꿔 결과를 비교하세요.

## 개념과 복습 순서

- SELECT는 결과 열을 정하고 WHERE는 개별 행을 거릅니다. GROUP BY는 행을 묶고 HAVING은 집계한 그룹을 거릅니다.
- SELECT → 함수 → 집계 → JOIN → 서브쿼리 순서로 결과를 예측한 뒤, 연습용 스키마에서 한 문장씩 실행하세요.
- JDBC에서는 SQL과 바인딩 값, 반환 행을 Java 객체에 넣는 위치를 찾아보세요. DDL·DML은 조회문과 분리해 연습하세요.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [1_DQL.sql L4](sql-lessons/1_DQL.sql#L4) · SELECT에 나열한 항목이 결과 열이 됩니다. 같은 FROM을 유지하면서 열 목록을 바꿔 결과를 비교하세요.
- [3_GROUP_BY_HAVING.sql L44](sql-lessons/3_GROUP_BY_HAVING.sql#L44) · 기존 주석의 요지는 집계가 끝난 뒤 평균으로 그룹을 거른다는 것입니다. 이 예제는 부서별 평균이 3,000,000 이상인 부서만 남깁니다.
- [3_GROUP_BY_HAVING.sql L24](sql-lessons/3_GROUP_BY_HAVING.sql#L24) · 이 실습 줄에는 문법 오류가 남아 있습니다. 직급별 보너스 값이 있는 사람 수를 세려면 SELECT JOB_CODE, COUNT(BONUS) FROM EMPLOYEE GROUP BY JOB_CODE; 로 비교해 보세요. COUNT(열)은 NULL을 세지 않습니다.
- [4_JOIN.sql L25](sql-lessons/4_JOIN.sql#L25) · EMPLOYEE.DEPT_CODE와 DEPARTMENT.DEPT_ID가 같은 행이 연결됩니다. 부서 정보가 없는 사원도 필요하다면 LEFT JOIN에서 어떤 열이 NULL이 되는지 예측해 보세요.
