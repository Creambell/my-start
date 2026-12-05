-- VIEW
-- SELECT쿼리 실행의 결과 화면을 저장한 객체
-- 논리적 가상 테이블 : 실질적인 데이터를 저장하고있지않으나 테이블을 사용하는것과
-- 동일하게 사용 가능

SELECT * FROM USER_VIEWS; -- 사용자가 만든 뷰를 볼 수 있음

-- 사번, 이름, 부서명 ,근무지역 조회결과를 뷰 V_EMPLOYEE에 저장
CREATE VIEW V_EMPLOYEE2
AS SELECT EMP_ID,EMP_NAME,DEPT_TITLE,NATIONAL_NAME
FROM EMPLOYEE
    LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    LEFT JOIN LOCATION ON(LOCATION_ID = LOCAL_CODE)
    LEFT JOIN NATIONAL USING(NATIONAL_CODE);
    
---------------------SYSTEM--------------------    
--KH에게 VIEW생성 권한 부여(SYSTEM)
GRANT CREATE VIEW TO KH;    
----------------------------------------------

SELECT * FROM V_EMPLOYEE2;

SELECT * FROM EMPLOYEE
WHERE EMP_ID = 205;

-- EMPLOYEE테이블에서 사번 205번인 사원의 이름을 정중앙으로 변경
-- 업데이트 사용
UPDATE EMPLOYEE
SET EMP_NAME = '정중앙'
WHERE EMP_ID = 205;
-- 테이블변경은 뷰 변경으로 이어집니다.
SELECT * FROM V_EMPLOYEE2
WHERE EMP_ID = 205;

-- VIEW 구조
-- 뷰 정의시 사용한 쿼리 문장이 TEXT컬럼에 저장되며
-- !! 뷰가 실행될 때 TEXT에 기록된 SELECT문장이 다시 실행되면서 결좌를 보여줌!!
SELECT * FROM USER_VIEWS;
--실제로 데이터가 저장되있지는 않다.

ROLLBACK;

-- 사번,사원명,직급,성별,근무년수를 뷰 V_EMP_JOB에 저장
-- 이런 서브쿼리에는 반드시 별칭을 지정해줘야합니다.
CREATE VIEW V_EMP_JOB(사번,"사원 명","직급 명",성별,근무년수)
AS SELECT EMP_ID,EMP_NAME,JOB_NAME,DECODE(SUBSTR(EMP_NO,8,1),1,'남','여') 성별 ,
            EXTRACT(YEAR FROM SYSDATE) - EXTRACT(YEAR FROM HIRE_DATE) 근무년수
FROM EMPLOYEE
    JOIN JOB USING(JOB_CODE);
    
CREATE VIEW V_EMP_JOB(사번,"사원 명","직급 명",성별,근무년수)
AS SELECT EMP_ID,EMP_NAME,JOB_NAME,DECODE(SUBSTR(EMP_NO,8,1),1,'남','여') 성별 ,
            EXTRACT(YEAR FROM SYSDATE) - EXTRACT(YEAR FROM HIRE_DATE) 근무년수
FROM EMPLOYEE
    JOIN JOB USING(JOB_CODE);

SELECT * FROM V_EMP_JOB;

-- 생성된 뷰를 이용해 DML가능 => 뷰에서 요청한 DML문은 베이스 테이블도 변경
CREATE VIEW V_JOB
AS SELECT JOB_CODE, JOB_NAME
    FROM JOB;

SELECT * FROM JOB;
-- 뷰에서 본테이블을 만질수도 있다.
INSERT INTO V_JOB VALUES('J8','인턴');
UPDATE V_JOB SET JOB_NAME = '알바' WHERE JOB_CODE = 'J8';
DELETE FROM V_JOB WHERE JOB_CODE = 'J8';

-- 뷰에서 DML명령어로 조작이 불가능한 경우
-- 1. 뷰 정의에 포함되지 않은 컬럼을 조작할때
CREATE VIEW V_JOB2
AS SELECT JOB_CODE 
FROM JOB;

SELECT * FROM V_JOB2;

INSERT INTO V_JOB2 VALUES('J8','인턴'); -- 셀렉을 하나만해서 안되요
UPDATE V_JOB2 SET JOB_NAME = '인턴' WHERE JOB_CODE = 'J7';
-- 잡네임이 없는데 넣는다고해서 안되요
DELETE FROM V_JOB2 WHERE JOB_NAME = '사원'; -- 잡네임이없어서 삭제도 못해요

-- 2. 뷰에 포함되지 않은 컬럼중에 베이스 테이블 컬럼이 NOT NULL제약조건일 경우
CREATE VIEW V_JOB3
AS SELECT JOB_NAME
    FROM JOB;
    
SELECT * FROM V_JOB3;
INSERT INTO V_JOB3 VALUES('인턴');
-- 잡코드에는 프리마리키가 들어가있어서 NOT NULL이 적용되있어서 안됩니다.

-- 3. 산술표현식으로 정의된 경우
CREATE VIEW EMP_SAL
AS SELECT EMP_ID,EMP_NAME,SALARY,(SALARY +(SALARY*NVL(BONUS, 0)))*12 연봉
    FROM EMPLOYEE;
    
SELECT * FROM EMP_SAL;

INSERT INTO EMP_SAL VALUES(800,'류라라',3000000,36000000);
UPDATE EMP_SAL SET 연봉 = 80000000 WHERE EMP_ID = 200;
-- 내가 정한 셀렉과 달리 정해주고있기때문에 들어갈수가 없습니다.
DELETE FROM EMP_SAL WHERE 연봉 = 124800000;
-- 근데 삭제는 가능

-- 4. 그룹함수나 GROUP BY절을 포함한 경우
CREATE VIEW V_GROUPDEPT
AS SELECT DEPT_CODE, SUM(SALARY) 합계 , AVG(SALARY) 평균
    FROM EMPLOYEE
    GROUP BY DEPT_CODE;
    
SELECT * FROM V_GROUPDEPT;

INSERT INTO V_GROUPDEPT VALUES('D10',6000000,400000);
-- 값이 고정되있기때문에 그 자리에 인설트 할수가없다.
-- 당연히 딜리트와 업데이트도 불가능하다.

-- 5. DISTINCT를 포함한 경우
CREATE VIEW V_DT_EMP
AS SELECT DISTINCT JOB_CODE
    FROM EMPLOYEE;

SELECT * FROM V_DT_EMP;

INSERT INTO V_DT_EMP VALUES('J9');
-- 디스틴스로 중복을 걸러냈는데 새거를 넣을수는 없습니다.
UPDATE V_DT_EMP SET JOB_CODE = 'J9' WHERE JOB_CODE = 'J7';
DELETE FROM V_DT_EMP WHERE JOB_CODE = 'J1';

-- 6. JOIN을 이용해 여러 테이블을 연결한 경우
CREATE VIEW V_JOINEMP
AS SELECT EMP_ID, EMP_NAME, DEPT_TITLE
    FROM EMPLOYEE
    JOIN DEPARTMENT ON (DEPT_CODE = DEPT_ID);
    
SELECT * FROM V_JOINEMP;

INSERT INTO V_JOINEMP VALUES(888,'류라라','총무부');
-- 조인 뷰에 의하여 하나 이상의 기본테이블을 수정할수없습니다.
-- 업데이트는 키-보존된것이 아니라 수정 불가능합니다.
-- 딜리트는 가능합니다.

-- VIEW 옵션
/*
CREATE [OR REPLACE] [FORCE|NOFORCE] VIEW 뷰이름[(ALIAS[, ALIAS...])]
AS SUBQUERY
[WITH CHECK OPTION]
[WITH READ ONLY]
*/
-- 1. OR REPLACE : 기존에 동일한 뷰이름이 존재하는경우 덮어쓰고 아니면 새로 생성 원래 기본적으로 넣는 옵션
CREATE OR REPLACE VIEW V_MEP1
AS SELECT EMP_NO, EMP_NAME
    FROM EMPLOYEE;
    
SELECT * FROM V_MEP1;
-- 덮어씌워주는 옵션 OR REPLACE *******
CREATE OR REPLACE VIEW V_MEP1
AS SELECT EMP_NAME, SALARY,PHONE
    FROM EMPLOYEE;

-- 2. FORCE/NOFORCE 강제하다 / NOFORCE는 DEFAULT
CREATE OR REPLACE NOFORCE VIEW V_EMP2
AS SELECT TCODE,TNAME,TCONTENT
    FROM TT;

CREATE OR REPLACE FORCE VIEW V_EMP2 -- 이런 테이블없는데 강제적으로 만들게해줘요
AS SELECT TCODE,TNAME,TCONTENT -- 서브쿼리에 사용된 테이블이 존재하지않아도 뷰생성.
    FROM TT;

-- 3. WITH CHECK OPTION
CREATE OR REPLACE VIEW V_EMP3
AS SELECT * 
    FROM EMPLOYEE
    WHERE DEPT_CODE = 'D9'
WITH CHECK OPTION;

SELECT * FROM V_EMP3;

UPDATE V_EMP3
SET DEPT_CODE = 'D1'
WHERE EMP_ID = 201;

UPDATE V_EMP3
SET PHONE = '01045681111'
WHERE EMP_ID = 201;

INSERT INTO V_EMP3 -- 체크를 D9로 해놨기때문에 D9 가 아니면 전부 오류가 납니다
VALUES(200,'선동일','650215-1543027','example@example.invalid','01073471438','D1','J1','S1',8000000,
0.3,NULL,SYSDATE,NULL,'N');
INSERT INTO V_EMP3 -- 체크를 D9로 해놨기때문에 D9 가 아니면 전부 오류가 납니다
VALUES(200,'선동일','650215-1543027','example@example.invalid','01073471438','D9','J1','S1',8000000,
0.3,NULL,SYSDATE,NULL,'N');
-- 4. WITH READ ONLY
CREATE OR REPLACE VIEW V_DEPT
AS SELECT * FROM DEPARTMENT
WITH READ ONLY;

SELECT * FROM V_DEPT;
INSERT INTO V_DEPT VALUES('D10','해외영업4부','L1');
UPDATE V_DEPT SET LOCATION_ID = 'L2' WHERE DEPT_ID = 'D1';
DELETE FROM V_DEPT;
-- 읽기, 셀렉만 가능한 리드 온니 옵션입니다.












    
    
    
 
    
    
    
    