-- SEQUENCE : 자동 번호 발생기 게시판이나 댓글 사용할때 쓰임
CREATE SEQUENCE SEQ_TEST
START WITH 300
INCREMENT BY 5
MAXVALUE 320
NOCYCLE
NOCACHE;

SELECT * FROM USER_SEQUENCES;

--시퀀스명.CURRVAL : 현재 생성된 시퀀스의 값 (NEXTVAL에 의해 마지막으로 리턴된 값
--       / .NEXTVAL : 시퀀스를 증가 시킴 = CURRVAL + INCREMENT BY 
--          최초로 시퀀스를 실행시키기도해요.
SELECT SEQ_TEST.CURRVAL FROM DUAL;
-- 시퀀스 SEQ_TEST.CURRVAL은 이 세션에서는 정의 되어 있지 않습니다
SELECT SEQ_TEST.NEXTVAL FROM DUAL; -- 먼저 실행
-- 설정한 값을 초과하면 오류가 납니다.
-- 그래서 라스트 벨류값은 325가 찍힙니다.
SELECT * FROM USER_SEQUENCES;

-- 문제생기면 DROP추천
--객체 변경은 ALTER 시퀀스는 객체입니다.
ALTER SEQUENCE SEQ_TEST
INCREMENT BY 20
MAXVALUE 400
MINVALUE 200
CYCLE;
-- 사이클을 돌려놔서 MAX치를 넘어가면 200으로 돌아와요.
SELECT SEQ_TEST.CURRVAL FROM DUAL;
SELECT SEQ_TEST.NEXTVAL FROM DUAL;


INSERT INTO EMPLOYEE
VALUES(SEQ_TEST.NEXTVAL, '류라라','000101-4123547','example@example.invalid','01045458787'
        ,'D2','J7','S3',5000000,0.1,200,SYSDATE,NULL,DEFAULT);











