create sequence SEQ_BOARD nocache;
create sequence seq_reply nocache;


alter table EMP
add primary key(EMPNO);

create table board(
    board_no number primary key,
    title varchar2(60) not null,
    content clob not null,
    writer number not null,
    count number default 0,
    create_date date default sysdate,
    update_date date default sysdate,
    is_notice char(1) default 'N' check(is_notice in('Y','N')),
    status char(1) default 'Y' check(status in('Y','N')),
    foreign key(writer) references emp
);

create table reply(
    reply_no number primary key,
    content varchar2(3000) not null,
    writer number not null,
    create_date date default sysdate,
    update_date date default sysdate,
    ref_board number not null,
    status char(1) default 'Y' check(status in('Y','N')),
    foreign key(writer) references emp,
    foreign key(ref_board) references board
);

select board_no,TITLE,CONTENT,EMPNO,writer as ename,count,CREATE_DATE,
        UPDATE_DATE,IS_NOTICE,board.status
from board
    join emp on(writer = empno)
where board.status = 'Y'
order by board_no desc;

begin
    for i in 1..1234
    loop
        insert into board
        values(seq_board.nextval, i+100,i,7788,default,default,default,default,default);
    end loop;
end;
/
commit;





