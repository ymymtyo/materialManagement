CREATE TABLE user (
    userId INT AUTO_INCREMENT PRIMARY KEY,  -- ID（プライマリキー、自動インクリメント）
    userName VARCHAR(40)NOT NULL,     -- ユーザーネーム（NULL禁止、最大40文字）
    password VARCHAR(40) NOT NULL      -- パスワード（NULL禁止、最大40文字）
);

INSERT INTO user (userName, password) 
VALUES ('user001', '0001');