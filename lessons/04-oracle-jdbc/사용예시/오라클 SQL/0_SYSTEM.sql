-- 관리자 계정(시스템 계장)
/* 데이터베이스의 생성과 관리를 담당하는 슈퍼 유저 계정
    오브젝트의 생성, 변경, 삭제 등의 작업이 가능하며
        데이터베이스에 대한 모든 권한과 책임을 가짐 */
-- 사용자 계정
--   데이터베이스에 대한 질의(Query), 갱신 , 보고서 작성 등의 작업을 수행할 수 있는 계정
--   일반 계정은 보안을 위해 업무에 필요한 최소한의 권한만 가지는 것을 원칙으로 함

-- 사용자 계정 생성
[REDACTED: local credential or account setting]
DROP USER C##KH;

-- C##을 안 붙여도 계정 생성할 수 있는 설정
ALTER SESSION SET "_ORACLE_SCRIPT" = TRUE;

[REDACTED: local credential or account setting]
GRANT CONNECT, RESOURCE TO KH; --권한 한번에 부여
--GRANT CONNECT TO KH; -- 연결접근권한
--GRANT RESOURCE TO KH;

ALTER USER KH DEFAULT TABLESPACE SYSTEM QUOTA UNLIMITED ON SYSTEM;
-- KH라는 계정을 수정 , 테이블시스템 부여 , 크기 제약없음

[REDACTED: local credential or account setting]
GRANT RESOURCE, CONNECT TO SCOTT;

--select sysdate from dual;

alter session set "_oracle_script" = true;

[REDACTED: local credential or account setting]
grant resource, connect to SCOTT;
alter user SCOTT default tablespace system quota unlimited on system;

alter session set "_oracle_script" = true;

[REDACTED: local credential or account setting]
grant resource, connect to SCOTT;
alter user SCOTT default tablespace system quota unlimited on system;