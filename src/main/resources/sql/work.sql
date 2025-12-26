
CREATE TABLE work (
    id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
    materialId  VARCHAR(50) NOT NULL,
    arrivalDay date,
    arrivalWeight DECIMAL(10, 1),
    lotNo VARCHAR(50),
    orderNo int,
    customerName varchar(50),
    goodsName varchar(200),
    materialName varchar(50),
    workingDay timestamp,
    useWeight DECIMAL(10, 1),
    useLotNo VARCHAR(50),
    userName varchar(20), 
    memo varchar(50)
    );
    
    
    INSERT INTO work (
    materialId,
    arrivalDay,
    arrivalWeight,
    lotNo,
    orderNo,
    customerName,
    goodsName,
    materialName,
    workingDay,
    useWeight,
    useLotNo,
    userName,
    memo
) VALUES (
    'SUS304',                   -- materialId
    NULL,               -- arrivalDay (DATE 型は 'YYYY-MM-DD' 形式)
    NULL,                       -- arrivalWeight（値が無い場合は NULL）
    NULL,                       -- lotNo（値が無い場合は NULL）
    1,                          -- orderNo（整数なので先頭の 0 は不要）
    '〇〇工業',                 -- customerName
    'パイプ',                   -- goodsName
    'SUS304',                   -- materialName
    '2025-10-05 00:00:00',      -- workingDay (TIMESTAMP 型は 'YYYY-MM-DD HH:MM:SS' 形式)
    10.0,                       -- useWeight
    '251001',                   -- useLotNo
    '山川',                     -- userName
    '特急案件'                  -- memo
);


select * from work;