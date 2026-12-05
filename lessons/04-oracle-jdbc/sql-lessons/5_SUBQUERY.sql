-- SUBQUERY : 하나의 SQL문 안에 포함된 또다른 SQL문
-- 부서코드가 노옹철 사원과 같은 소속의 직원 명단 조회
-- 1) 노옹철 사원의 부서 코드
SELECT DEPT_CODE
FROM EMPLOYEE
WHERE EMP_NAME = '노옹철'; -- D9

-- 2) D9에 소속된 직원 명단 조회
SELECT EMP_NAME
FROM EMPLOYEE
WHERE DEPT_CODE = 'D9';

-- 1) + 2)
SELECT EMP_NAME
FROM EMPLOYEE
WHERE DEPT_CODE = 
(SELECT DEPT_CODE FROM EMPLOYEE WHERE EMP_NAME='노옹철');

-- 전 직원의 평균 급여보다 많은 급여를 받고 있는 직원싀 사번,이름.직급콛, 급여 조회
SELECT AVG(SALARY) FROM EMPLOYEE;


-- 2) 보다 많이 받는 사원,이름,직급코드,급여 조회
SELECT EMP_ID, EMP_NAME,JOB_CODE,SALARY
FROM EMPLOYEE
WHERE SALARY > 3047662.60869565217391304347826086956522;

--위 문들을 합체
SELECT EMP_ID,EMP_NAME, JOB_CODE, SALARY
FROM EMPLOYEE
WHERE SALARY > (SELECT AVG(SALARY) FROM EMPLOYEE);

--단일행 서브쿼리 : 서브쿼리의 조회 결과 행 갯수가 1개일 때
-- 단일행 서브쿼리 앞에는 일반 전사보다 큭
-- 노옹철 사원의 급여보다 많이 받는 직원의 사번,이름,부서코드,직급코도,급여 조회
SELECT EMP_ID, EMP_NAME,DEPT_CODE,JOB_CODE,SALARY
FROM EMPLOYEE
WHERE SALARY > (SELECT SALARY FROM EMPLOYEE WHERE EMP_NAME = '노옹철');

--가장 적은 급여를 받는 직원의 사번,이름,부서코드,급여,입사일 조회
SELECT EMP_ID,EMP_NAME,JOB_CODE,DEPT_CODE,SALARY,HIRE_DATE
FROM EMPLOYEE
WHERE SALARY = (SELECT MIN(SALARY) FROM EMPLOYEE);

--전 직원의 급여 평균보다 적은 급여를 받는 직원의 이름, 직급코드, 부서코드, 급여 조회
-- 직급 순 정렬
SELECT EMP_NAME,JOB_CODE,DEPT_CODE,SALARY
FROM EMPLOYEE
WHERE SALARY < (SELECT AVG(SALARY) FROM EMPLOYEE);

-- 서브쿼리는 SELECT, WHERE, HAVING, FROM절에서도 사용 가능
-- 부서별 급여의 합계 중 가장 큰 부서의 부서 명, 급여 합계 조회
-- 1) 부서 별 큰 급여 합계
SELECT MAX(SUM(SALARY))
FROM EMPLOYEE
GROUP BY DEPT_CODE; -- 17700000

-- 2) 부서별 급여 합계가 17700000인 곳의 부서명, 급여 합계 조회
SELECT DEPT_TITLE, SUM(SALARY)
FROM DEPARTMENT
    JOIN EMPLOYEE ON(DEPT_CODE = DEPT_ID)
GROUP BY DEPT_TITLE
HAVING SUM(SALARY) = (SELECT MAX(SUM(SALARY)) -- HAVING은 그룹함수의 조건식
                        FROM EMPLOYEE
                        GROUP BY DEPT_CODE); -- 17700000
--다중행 서브쿼리 :서브쿼리의 조회 결과 행 갯수가 여러개일 때
-- IN/NOT IN : 여러 개의 결과 값 중에서 한 개라도 일치하는 값이 있다면/없다면
-- > ANY, < ANY : 여러 개의 결과 값 중에서 한 개라도 큰/작은 경우
--                  가장 작은값보다 큰지/가장 큰 값보다 작은지
-- > ALL, < ALL : 모든 값보다 큰/작은 경우
--                  가장 큰 값보다 큰지/가장 작은 값보다 작은지
-- 부서 별 최고 급여를 받는 직원의 이름, 직급코드,부서코드.급여조회

-- 1) 부서별 최고급여
SELECT MAX(SALARY)
FROM EMPLOYEE
GROUP BY DEPT_CODE;

-- 2) 이름과 직급코드 부서코드 급여조회
SELECT EMP_NAME, JOB_CODE,DEPT_CODE,SALARY
FROM EMPLOYEE
WHERE SALARY IN (8000000,3900000,3660000,2550000,2890000,3760000,2490000);

--)1 + 2
SELECT EMP_NAME, JOB_CODE,DEPT_CODE,SALARY
FROM EMPLOYEE
WHERE SALARY IN (SELECT MAX(SALARY)
                    FROM EMPLOYEE
                    GROUP BY DEPT_CODE);
-- 관리자와 일반 직원에 해당하는 사원 정보 추출
-- 사번,이름,부서명,직급,구분(관리자/직원)

-- 1) 관리자에 해당하는 사원 번호 조회
SELECT DISTINCT MANAGER_ID -- 중복제거 디스틴스
FROM EMPLOYEE
WHERE MANAGER_ID IS NOT NULL; -- 널 제거

--2) 직원의 사번, 이름, 부서명, 직급 조회
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME
FROM EMPLOYEE 
    LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE);
    
--3) 관리자에 해당하는 직원에 대한 정보 추출
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME
FROM EMPLOYEE
LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE)
WHERE EMP_ID IN (SELECT DISTINCT MANAGER_ID
                    FROM EMPLOYEE
                    WHERE MANAGER_ID IS NOT NULL);
--4) 관리자가 아닌 직원에 대한 정보 추출
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME
FROM EMPLOYEE
LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE)
WHERE EMP_ID NOT IN (SELECT DISTINCT MANAGER_ID
                    FROM EMPLOYEE
                    WHERE MANAGER_ID IS NOT NULL);
                
--5) 3+4 
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME, '관리자' 구분
FROM EMPLOYEE
LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE)
WHERE EMP_ID IN (SELECT DISTINCT MANAGER_ID
                    FROM EMPLOYEE
                    WHERE MANAGER_ID IS NOT NULL)
UNION
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME, '직원' 구분
FROM EMPLOYEE
LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE)
WHERE EMP_ID NOT IN (SELECT DISTINCT MANAGER_ID
                    FROM EMPLOYEE
                    WHERE MANAGER_ID IS NOT NULL);

--) 짧게
SELECT EMP_ID,EMP_NAME,DEPT_TITLE,JOB_NAME,
        CASE WHEN EMP_ID IN (SELECT DISTINCT MANAGER_ID
        FROM EMPLOYEE
        WHERE MANAGER_ID IS NOT NULL) THEN '관리자'
        ELSE '직원'
        END 구분
FROM EMPLOYEE
LEFT JOIN DEPARTMENT ON(DEPT_CODE = DEPT_ID)
    JOIN JOB USING(JOB_CODE);

-- 대리 직급의 직원들 중에서 과장 직급의 최소 급여보다 ANY
-- 많이 받는 직원의 사번,이름,직급,급여 조회
SELECT EMP_ID,EMP_NAME,JOB_NAME,SALARY
FROM EMPLOYEE
    JOIN JOB USING(JOB_CODE)
WHERE JOB_NAME = '대리'
        AND SALARY > (SELECT MIN(SALARY)
                        FROM EMPLOYEE
                            JOIN JOB USING(JOB_CODE)
                        WHERE JOB_NAME='과장');
                        
-- ANY로 바꿔서 쓰면                        
SELECT EMP_ID,EMP_NAME,JOB_NAME,SALARY
FROM EMPLOYEE
    JOIN JOB USING(JOB_CODE)
WHERE JOB_NAME = '대리'
        AND SALARY > ANY(SELECT SALARY
                        FROM EMPLOYEE
                            JOIN JOB USING(JOB_CODE)
                        WHERE JOB_NAME='과장');                        

-- 차장 직급의 급여 중 가장 큰 값보다 많이 받는 과장 직급의 사번,이름,직급,급여조회
SELECT EMP_ID,EMP_NAME,JOB_NAME,SALARY
FROM EMPLOYEE
    JOIN JOB USING(JOB_CODE)
WHERE JOB_NAME = '과장'
        AND SALARY > ALL(SELECT SALARY
                        FROM EMPLOYEE
                             JOIN JOB USING(JOB_CODE)
                        WHERE JOB_NAME = '차장');



--다중열 서브쿼리 : 스버쿼리 SELECT절에 나연된 항목 수가 여러개일때
-- 퇴사한 여직원과 같은 부서, 같은 직급에 해당하는사원의 이름, 직급코드,부서코드,입사일 조회
SELECT EMP_NAME,JOB_CODE,DEPT_CODE,HIRE_DATE
FROM EMPLOYEE
WHERE DEPT_CODE =(SELECT DEPT_CODE
            FROM EMPLOYEE
            WHERE SUBSTR(EMP_NO,8,1) = 2 AND ENT_YN = 'Y')
        AND JOB_CODE = (SELECT JOB_CODE
            FROM EMPLOYEE
            WHERE SUBSTR(EMP_NO,8,1) = 2 AND ENT_YN = 'Y')
        AND EMP_NAME != (SELECT EMP_NAME
            FROM EMPLOYEE
            WHERE SUBSTR(EMP_NO,8,1) = 2 AND ENT_YN = 'Y');
--이것을 조금 더 짧게 다중열 쿼리
SELECT EMP_NAME,JOB_CODE,DEPT_CODE,HIRE_DATE
FROM EMPLOYEE
WHERE (DEPT_CODE,JOB_CODE) IN (SELECT DEPT_CODE, JOB_CODE
                                FROM EMPLOYEE
                                WHERE SUBSTR(EMP_NO,8,1) = 2 AND ENT_YN = 'Y')
        AND EMP_NAME != (SELECT EMP_NAME
                            FROM EMPLOYEE
                            WHERE SUBSTR(EMP_NO,8,1) = 2 AND ENT_YN = 'Y');


--다중행 다중열 서브쿼리 :  서브쿼리 조회 결과 행 수와 여러개있때
-- 자기 직급의 평균 급여를 받고 있는 직원의 사번, 이름, 직급코드,급여 조회
-- 단, 급여 평균은 십만원 단위로 계산(TRUNC(컬럼명, -5))
-- 1) 직급별 평균 급여
SELECT JOB_CODE, TRUNC(AVG(SALARY),-5)
FROM EMPLOYEE
GROUP BY JOB_CODE;

--2) 
SELECT EMP_ID,EMP_NAME,JOB_CODE,SALARY
FROM EMPLOYEE
WHERE (JOB_CODE,SALARY) IN (SELECT JOB_CODE, TRUNC(AVG(SALARY),-5)
                            FROM EMPLOYEE
                            GROUP BY JOB_CODE);

-- 인라인 뷰 : FROM절에 서브쿼리 사용 서브쿼리는 ()가 필수
-- 전 직원 중 급여가 높은 상위 5명의 이름, 급여 조회
-- 컬럼 행에 숫자를 얻고싶을때 ROWNUM을 사용 
-- FROM 절이 확정되면 ROWNUM을 넣을수있다.
-- 순서가 안맞기떄문에 표를 위한 차순을하고싶으면 인라인 뷰가 필수이다.
SELECT EMP_NAME,SALARY
FROM EMPLOYEE 
WHERE ROWNUM <=5
ORDER BY SALARY DESC;

SELECT ROWNUM,EMP_NAME,SALARY -- FROM절에 별칭을 해주면 SELECT절에도 별칭으로 바꿔야함.
-- SELECT * 가능 || SELECT ROWNUM, "사탕".* // ROWNUM * 는 불가능해요.
FROM (SELECT EMP_NAME, SALARY -- OR * 판을 먼저깔았어요
        FROM EMPLOYEE         -- SELECT문은 5번째로 실행되는걸 기억해야해요.
        ORDER BY SALARY DESC) "사탕"
WHERE ROWNUM <=5;

-- 급여 평균 3위 안에 드는 부서의 부서코드와 부서 명, 평균 급여 조회
SELECT DEPT_TITLE,S
FROM (SELECT DEPT_TITLE, AVG(SALARY) S
        FROM EMPLOYEE
                JOIN DEPARTMENT ON (DEPT_CODE=DEPT_ID)
            GROUP BY DEPT_TITLE
            ORDER BY AVG(SALARY) DESC)
WHERE ROWNUM <=3;

-- RANK() OVER, DENSE_RANK() OVER 알아서 순위를 맥여줍니다.
SELECT RANK() OVER(ORDER BY SALARY DESC) 순위, EMP_NAME, SALARY FROM EMPLOYEE;
SELECT DENSE_RANK() OVER(ORDER BY SALARY DESC) 순위, EMP_NAME, SALARY FROM EMPLOYEE;














