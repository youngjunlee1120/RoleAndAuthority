/*DML 스크립트*/

INSERT INTO member VALUES('admin','1234', '관리자', '010-2778-2348');
INSERT INTO member VALUES('lim','1234', '임용수', '010-0000-0001');

INSERT INTO role VALUES('ROLE_ADMIN', '모든 권한', '모든 권한을 가지는 역할');

INSERT INTO member_role VALUES('ROLE_ADMIN', 'admin');

INSERT INTO authority VALUES('ROLE_ALL', '모든 권한', '모든 권한을 가지는 역할');

INSERT INTO role_authority VALUES('ROLE_ALL', 'ROLE_ADMIN');