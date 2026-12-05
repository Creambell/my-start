--PL/SQL : 오라클 자체에 내장되어있는 절차적 언어
-- 선언부  : DECLARE,변수,상수 선언
-- 실행부  : BEGIN,제어문,반복문 등 로직 기술
-- 예외처리부 : EXCEPTION, 예외 발생 시 처리할 문장 기술
SET SERVEROUTPUT ON;

BEGIN 
    DBMS_OUTPUT.PUT_LINE('HELLO WORLD');
    -- SYSO와 똑같은 문장입니다.
END;
/

DECLARE
    EMP_ID NUMBER;
    EMP_NAME VARCHAR2(30);
    
    -- := 대입연산자입니다 자바의 = 과 같습니다.
    PI CONSTANT NUMBER := 3.14;
BEGIN 
    EMP_ID :=888;
    EMP_NAME := '류라라';
    DBMS_OUTPUT.PUT_LINE('EMP_ID : '||EMP_ID); -- DB에서는 리퍼럴이면 무조건
    DBMS_OUTPUT.PUT_LINE('EMP_NAME : '||EMP_NAME); --싱글컨텐션과 ||를 씁니다.
    DBMS_OUTPUT.PUT_LINE('PI :'|| PI); 
END;
/

DECLARE
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
BEGIN
    EMP_ID :=888;
    EMP_NAME := '류라라';
    DBMS_OUTPUT.PUT_LINE('EMP_ID : '||EMP_ID); -- DB에서는 리퍼럴이면 무조건
    DBMS_OUTPUT.PUT_LINE('EMP_NAME : '||EMP_NAME); --싱글컨텐션과 ||를 씁니다.
    DBMS_OUTPUT.PUT_LINE('PI :'|| PI); 
END;
/


DECLARE--변수            컬럼
    EMP_ID EMPLOYEE.EMP_ID%TYPE; -- 레퍼런스 변수
    EMP_NAME EMPLOYEE.EMP_NAME%TYPE;
BEGIN
    SELECT EMP_ID, EMP_NAME -- 컬럼
    INTO EMP_ID,EMP_NAME -- 변수
    FROM EMPLOYEE
    WHERE EMP_ID = '&EMP_ID'; --컬럼 자바의  SC.스캐너와 같습니다. &를 씁니다.
    
    DBMS_OUTPUT.PUT_LINE('EMP_ID : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('EMP_NAME : ' || EMP_NAME);
END;
/

--레퍼런스 변수로 emp_id,emp_name,dept_code, job_code,salary를 선언하고
--EMPLOYEE테이블에서 사번,이름,직급코드,부서코드,급여를 조회하고
--선언한 레퍼런스 변수에 담아 출력하시오
--단, 입력받은 일므과 일치하는 조건의 직원을 조회하세요
DECLARE 
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
    EMP_NAME EMPLOYEE.EMP_NAME%TYPE;
    DEPT_CODE DEPARTMENT.DEPT_CODE%TYPE;
    JOB_CODE JOB.JOB_CODE%TYPE;
    SALARY EMPLOYEE.SALARY%TYPE;
BEGIN
    SELECT EMP_ID,EMP_NAME,DEPT_DOE,JOB_CODE,SALAAR
    INTO EMP_ID,EMP_NAME,DEPT_CODE,JOB_CODE,SALARY
    FROM EMPLOYEE
    
    WHERE EMP_NAME = "사원 명')
    
    DBMS_OUTPUT.PUT_LINE('EMP_ID : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('EMP_NAME : ' || EMP_NAME);
    
END;
/

DECLARE
    E EMPLOYEE%(ROWTYPE)
BEGIN
    SELECT *
    INT E
    FROM EMPLOYEE
    WHERE EMP_ID = '41D';
    
     DBMS_OUTPUT.PUT_LINE('EMP_ID : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('EMP_ID : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('EMP_ID : ' || EMP_ID);
END;
/

--조건문(선택문)
-- IF ~ THEN ~ END IF = 단일 IF문
-- EMP_ID를 입력받아 해당 사원의 사번,이름,급여,보너스율 출력
-- 단, 보너스를 받지 않는 사원은 보너스율 출력 전 "보너스를 지급받지않는사원입니다"

DECLARE
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
    EMP_NAME EMPLOYEE.EMP_NAME%TYPE;
    SALARY EMPLOYEE.SALARY%TYPE;
    BONUS EMPLOYEE.BONUS%TYPE;
BEGIN
    SELECT EMP_ID,EMP_NAME,SALARY,NVL(BONUS,0)
    INTO EMP_ID,EMP_NAME,SALARY,BONUS
    FROM EMPLOYEE
    WHERE EMP_ID = '&EMP_ID'; -- 200~...
    
    DBMS_OUTPUT.PUT_LINE('사번 : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('이름 : ' || EMP_NAME);
    DBMS_OUTPUT.PUT_LINE('급여 : ' || SALARY);
    
    --BONUS IN NULL 하면 NULL 비교가능
    IF(BONUS = 0)
        THEN DBMS_OUTPUT.PUT_LINE('보너스를 지급받지 않는 사원입니다');
    END IF;
        
    DBMS_OUTPUT.PUT_LINE('보너스율 : ' || BONUS*100|| '%' );
    
END;

    
-- IF~THEN~ELSE~END IF = IF~ELSE문
-- EMP_ID를 입력받아 해당 사원의 사번,이름,부서명,소속 출력
-- TEAM변수를 만들어 소속이 KO인 사원은 국내팀, 아닌 사원은 해외팀으로 저장

DECLARE
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
    EMP_NAME EMPLOYEE.EMP_NAME%TYPE;
    DEPT_TITEL DEPARTMENT.DEPT_TITLE%TYPE;
    NATIONAL_CODE LOCATION.NATIONAL_CODE%TYPE;
    TEAM VARCHAR2(20);
BEGIN
    SELECT EMP_ID,EMP_NAME,DEPT_TITLE,NATIONAL_CODE
    INTO EMP_ID,EMP_NAME,DEPT_TITLE,NATIONAL_CODE
    FROM EMPLOYEE
        LFET JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
        LFET JOIN LOCATION ON(LOCATION_ID = LOCAL_CODE)
    WHERE EMP_ID = '&ID';
    
    IF NATIONAL_CODE = 'KO'
        THEN TEAM :='국내팀';
     ELSE
        TEAM :='해외팀';
    END IF;
    
    DBMS_OUTPUT.PUT_LINE('사번 : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('이름 : ' || EMP_NAME);
    DBMS_OUTPUT.PUT_LINE('부서명 : ' || DEPT_CODE);
    DBMS_OUTPUT.PUT_LINE('소속 : ' || NATIONAL_CODE);
END;
/

DECLARE -- PPT 자료
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
    EMP_NAME EMPLOYEE.EMP_NAME%TYPE;
    DEPT_TITLE DEPARTMENT.DEPT_TITLE%TYPE;
    NATIONAL_CODE LOCATION.NATIONAL_CODE%TYPE;
    TEAM VARCHAR2(20);

BEGIN
    SELECT EMP_ID, EMP_NAME, DEPT_TITLE, NATIONAL_CODE
    INTO EMP_ID, EMP_NAME, DEPT_TITLE, NATIONAL_CODE
    FROM EMPLOYEE E, DEPARTMENT D, LOCATION L
    WHERE E.DEPT_CODE = D. DEPT_ID
    AND D.LOCATION_ID = L.LOCAL_CODE
    AND EMP_ID = '&EMP_ID';

    IF(NATIONAL_CODE = 'KO') THEN TEAM := '국내팀';
     ELSE TEAM := '해외팀';
    END IF;

    DBMS_OUTPUT.PUT_LINE('사번 : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('이름 : ' || EMP_NAME);
    DBMS_OUTPUT.PUT_LINE('부서 : ' || DEPT_TITLE);
    DBMS_OUTPUT.PUT_LINE('소속 : ' || TEAM);

END;
/

-- 사원의 연봉을 구하는 PL/SQL 블럭 작성
-- 사용자에게 사번을 받아와 그 사원의 전체 정보를 VEMP에 저장 후
-- VEMP를 이용하여 연봉 계산(보너스가 있는 사원은 보너스도 포함하여 계산)
-- 연봉 계산 결과 값은 YSALARY에 저장
-- 급여 이름 연봉(\1,000,000 형식)로 출력

DECLARE
    EMP_ID EMPLOYEE.EMP_ID%TYPE;
    SALARY EMPLOYEE.SALARY%TYPE;
    BONUS EMPLOYEE.BONUS%TYPE;
    VEMP VARCHAR2(20);
BEGIN
    SELECT EMP_ID,SALARY,BONUS
    INTO EMP_ID,SALARY,BONUS
    FROM EMPLOYEE
    WHERE EMP_ID = '%EMP_ID';
    

    DBMS_OUTPUT.PUT_LINE('급여 : ' || SALARY);
    DBMS_OUTPUT.PUT_LINE('사번 : ' || EMP_ID);
    DBMS_OUTPUT.PUT_LINE('연봉 : ' || SALARY*12);
    DBMS_OUTPUT.PUT_LINE('연봉 : ' || BONUS);
    
END;
/
--해답
DECLARE
    VEMP EMPLOYEE%ROWTYPE;
    YSALAY NUMBER;
BEGIN
    SELECT * INTO VEMP
    FROM EMPLOYEE
    WHERE EMP_ID = '&ID';
    
    IF VEMP.BONUS IN NULL
        THEN YSALRY := VEMP.SALARY*12;
    ELSE YSALARY := VEMP.SALARY*(1+VEMP.BONUS)*12;
    END IF;
    
    DBMS_OUTPUT.PUT_LINE(VEMP.SALARY||VEMP.EMP_NAME||YSALARY||TO_CHAR(YSALARY,'FML999,999,999'));
    
END;
/

-- IF~THEN~ELSIF~THEN~ELSE~END IF = IF ~ ELSE IF ~ ELSE
-- 점수를 입력받아 SCORE에 저장하고
-- 90점 이상은 A, 80점 이상은 B, 70점 이상은 C , 60점 이상은 D , 60점 미만은 F
-- 조건처리하여 GRADE변수에 저장
-- 출력 형식 : 당신의 점수는 N점이고 학점은 X학점입니다.
DECLARE
    SCORE INT; -- = NUMBER(30)
    GRADE CHAR(1);
BEGIN
    SCORE := '&점수';
    
    IF SCORE >= 90 THEN GRADE := 'A';
    ELSIF SCORE >= 80 THEN GRADE :='B';
    ELSIF SCORE >= 70 THEN GRADE :='C';
    ELSIF SCORE >= 60 THEN GRADE :='D';
    ELSE GRADE := 'F';
    END IF;
    
    DBMS_OUTPUT.PUT_LINE(
    '당신의 점수는' || SCORE || '점이고,학점은 ' || GRADE || '입니다.');
END;
/

-- CASE-WHEN-THEN-EDN = SWITCH문

DECLARE
    SCORE INT; -- = NUMBER(30)
    GRADE CHAR(1);
BEGIN
    SCORE := '&점수';
    
    GRADE :=CASE WHEN SCORE >= 90 THEN 'A'
                 WHEN SCORE >= 80 THEN 'B'
                 WHEN SCORE >= 70 THEN 'C'
                 WHEN SCORE >= 60 THEN 'D'
                 ELSE 'F'
            END;
    
    DBMS_OUTPUT.PUT_LINE(
    '당신의 점수는' || SCORE || '점이고,학점은 ' || GRADE || '입니다.');
END;
/

DECLARE
    DEPT_CODE EMPLOYEE.DEPT_CODE%TYPE;
    DNAME DEPARTMENT.DEPT_TITLE%TYPE;
BEGIN
    SELECT DEPT_CODE INTO DEPT_CODE
    FROM EMPLOYEE
    WHERE EMP_ID = '%ID';
    
--    DNAME := CASE WHEN DEPT_CODE = 'D1' THEN '인사관리부'
--                  WHEN DEPT_CODE = 'D2' THEN '회계관리부'
--                  WHEN DEPT_CODE = 'D3' THEN '마케팅부'
--            END; 이 친구들을 가볍게 제작가능
        DNAME := CASE DEPT_CODE   WHEN 'D1' THEN '인사관리부'
                                  WHEN 'D2' THEN '회계관리부'
                                  WHEN 'D3' THEN '마케팅부'
            END;    
END
/

-- 반복문
-- BASIC LOOP
/*
LOOP
    처리문
    조건문 : LOOP를 나갈 조건
END LOOP;
*/

DECLARE -- 일반 와일문의 느낌
    N NUMBER := 1;
BEGIN
    LOOP
        DBMS_OUTPUT.PUT_LINE(N);
        N := N +1;
        
--        IF N > 5 THEN EXIT;
--        END IF;
        EXIT WHEN N > 5;
    END LOOP;
END;
/

-- FOR LOOP
/*
FOR 인덱스 IN [REVERSE] 초기값..최종값
LOOP
    처리문
END LOOP;
*/
BEGIN -- 일반 포문의 느낌
    FOR N IN 1..5
    LOOP
        DBMS_OUTPUT.PUT_LINE(N);
        END LOOP;
END;
/

BEGIN 
    FOR I IN 1..10
    LOOP
        INSERT INTO CONS_NAME VALUES(I, I+100, I+200);
        END LOOP;
END;
/

-- WHILE LOOP
/*
WHILE 조건
LOOP
    처리문
END LOOP
*/
DECLARE -- 진짜 와일문
    N NUMBER := 1;
BEGIN
    WHILE N <=5
    LOOP
        DBMS_OUTPUT.PUT_LINE(N);
        N := N + 1;
    END LOOP;
END;
/

DECLARE -- 진짜 와일문
    N NUMBER := 5;
BEGIN
    WHILE N >= 1
    LOOP
        DBMS_OUTPUT.PUT_LINE(N);
        N := N - 1;
    END LOOP;
END;
/

-- 예외처리 
-- NO_DATA_FOUND : SELECT문이 아무런 데이터 행을 반환하지 못할때
-- DUP_VAL_ON_INDEX : UNIQUE제약을 갖는 컬럼에 중복되는 데이터가 들어갔을 때
-- ZERO_DIVIDE : 0으로 나눌 때

DECLARE
    NAME VARCHAR(30);
BEGIN
    SELECT EMP_NAME INTO NAME
    FROM EMPLOYEE
    WHERE EMP_ID = 9090;
EXCEPTION
    WHEN NO_DATA_FOUND
    THEN DBMS_OUTPUT.PUT_LINE('조회 결과가 없습니다.');
END;
/

BEGIN
    UPDATE EMPLOYEE
    SET EMP_ID = 201
    WHERE EMP_ID = 200;
EXCEPTION
    WHEN DUP_VAL_ON_INDEX
    THEN DBMS_OUTPUT.PUT_LINE('이미 존재하는 사번입니다.');
END;
/





