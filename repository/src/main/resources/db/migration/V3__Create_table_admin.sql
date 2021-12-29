CREATE TABLE `TRANSLATOR_ADMIN`
(
  `ID`                     BIGINT(20)   NOT NULL AUTO_INCREMENT,
  `USERNAME`               VARCHAR(50)  NOT NULL,
  `FIRSTNAME`              VARCHAR(50)  NOT NULL,
  `LASTNAME`               VARCHAR(50)  NOT NULL,
  `EMAIL`                  VARCHAR(255) NOT NULL,
  `CREATED`                DATETIME     NOT NULL,
  `PASSWORD_EXPIRED_UNTIL` DATETIME     DEFAULT NULL,
  `ROLE`                   INT(3)       NOT NULL,
  `PASSWORD`               VARCHAR(125) NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY (`USERNAME`)
) COLLATE = 'utf8mb4_unicode_ci';