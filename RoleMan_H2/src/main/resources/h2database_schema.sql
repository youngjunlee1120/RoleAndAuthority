/* 사용자 */
CREATE TABLE member (
   id VARCHAR2(32) NOT NULL, /* 아이디 */
   password VARCHAR2(64) NOT NULL, /* 비밀번호 */
   name VARCHAR2(32) NOT NULL, /* 이름 */
   tel VARCHAR2(16) NOT NULL /* 전화번호 */
);

COMMENT ON TABLE member IS '사용자';

COMMENT ON COLUMN member.id IS '아이디';

COMMENT ON COLUMN member.password IS '비밀번호';

COMMENT ON COLUMN member.name IS '이름';

COMMENT ON COLUMN member.tel IS '전화번호';

CREATE UNIQUE INDEX PK_member
   ON member (
      id ASC
   );

ALTER TABLE member
   ADD
      CONSTRAINT PK_member
      PRIMARY KEY (
         id
      );

/* 권한 설정 */
CREATE TABLE role_authority (
   authority VARCHAR2(32) NOT NULL, /* 권한 */
   role VARCHAR2(32) NOT NULL /* 역할 */
);

COMMENT ON TABLE role_authority IS '권한 설정';

COMMENT ON COLUMN role_authority.authority IS '권한';

COMMENT ON COLUMN role_authority.role IS '역할';

CREATE UNIQUE INDEX PK_role_authority
   ON role_authority (
      authority ASC,
      role ASC
   );

ALTER TABLE role_authority
   ADD
      CONSTRAINT PK_role_authority
      PRIMARY KEY (
         authority,
         role
      );

/* 권한 */
CREATE TABLE authority (
   authority VARCHAR2(32) NOT NULL, /* 권한 */
   label VARCHAR2(32) NOT NULL, /* 권한명 */
   descript VARCHAR2(256) /* 상세정보 */
);

COMMENT ON TABLE authority IS '권한';

COMMENT ON COLUMN authority.authority IS '권한';

COMMENT ON COLUMN authority.label IS '권한명';

COMMENT ON COLUMN authority.descript IS '상세정보';

CREATE UNIQUE INDEX PK_authority
   ON authority (
      authority ASC
   );

ALTER TABLE authority
   ADD
      CONSTRAINT PK_authority
      PRIMARY KEY (
         authority
      );

/* 역할 */
CREATE TABLE role (
   role VARCHAR2(32) NOT NULL, /* 역할 */
   label VARCHAR2(32) NOT NULL, /* 역할명 */
   descript VARCHAR2(256) /* 상세정보 */
);

COMMENT ON TABLE role IS '역할';

COMMENT ON COLUMN role.role IS '역할';

COMMENT ON COLUMN role.label IS '역할명';

COMMENT ON COLUMN role.descript IS '상세정보';

CREATE UNIQUE INDEX PK_role
   ON role (
      role ASC
   );

ALTER TABLE role
   ADD
      CONSTRAINT PK_role
      PRIMARY KEY (
         role
      );

/* 역할 설정 */
CREATE TABLE member_role (
   role VARCHAR2(32) NOT NULL, /* 역할 */
   id VARCHAR2(32) NOT NULL /* 아이디 */
);

COMMENT ON TABLE member_role IS '역할 설정';

COMMENT ON COLUMN member_role.role IS '역할';

COMMENT ON COLUMN member_role.id IS '아이디';

CREATE UNIQUE INDEX PK_member_role
   ON member_role (
      role ASC,
      id ASC
   );

ALTER TABLE member_role
   ADD
      CONSTRAINT PK_member_role
      PRIMARY KEY (
         role,
         id
      );

ALTER TABLE role_authority
   ADD
      CONSTRAINT FK_authority_TO_role_authority
      FOREIGN KEY (
         authority
      )
      REFERENCES authority (
         authority
      );

ALTER TABLE role_authority
   ADD
      CONSTRAINT FK_role_TO_role_authority
      FOREIGN KEY (
         role
      )
      REFERENCES role (
         role
      );

ALTER TABLE member_role
   ADD
      CONSTRAINT FK_role_TO_member_role
      FOREIGN KEY (
         role
      )
      REFERENCES role (
         role
      );

ALTER TABLE member_role
   ADD
      CONSTRAINT FK_member_TO_member_role
      FOREIGN KEY (
         id
      )
      REFERENCES member (
         id
      );