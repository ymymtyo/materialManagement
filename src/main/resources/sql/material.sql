    create table material(
    materialId varchar(50) NOT NULL PRIMARY KEY,
    materialKindId int REFERENCES materialKind(materialKindsId),
    materialName varchar(50)
    );

  
    
insert into material(materialId, materialKindId, materialName) values('S45C', 1, 'S45C');
insert into material(materialId, materialKindId, materialName) values('SS400', 1, 'SS400');
insert into material(materialId, materialKindId, materialName) values('SKD11', 1, 'SKD11');
insert into material(materialId, materialKindId, materialName) values('SUS304', 2, 'SUS304');
insert into material(materialId, materialKindId, materialName) values('SUS316', 2, 'SUS316');
insert into material(materialId, materialKindId, materialName) values('SUS430', 2, 'SUS430');
insert into material(materialId, materialKindId, materialName) values('FC200', 3, 'FC200');
insert into material(materialId, materialKindId, materialName) values('FCD450', 3, 'FCD450');
insert into material(materialId, materialKindId, materialName) values('A1050', 4, 'A1050');
insert into material(materialId, materialKindId, materialName) values('A2017', 4, 'A2017');
insert into material(materialId, materialKindId, materialName) values('A6061', 4, 'A6061');
insert into material(materialId, materialKindId, materialName) values('C1100', 5, 'C1100');
insert into material(materialId, materialKindId, materialName) values('C1220', 5, 'C1220');
insert into material(materialId, materialKindId, materialName) values('C3604', 6, 'C3604');
insert into material(materialId, materialKindId, materialName) values('C2801', 6, 'C2801');
insert into material(materialId, materialKindId, materialName) values('CAC406', 7, 'CAC406');
insert into material(materialId, materialKindId, materialName) values('CAC603', 7, 'CAC603');
insert into material(materialId, materialKindId, materialName) values('Ti-6Al-4V', 8, 'Ti-6Al-4V');
insert into material(materialId, materialKindId, materialName) values('inkoneru625', 9, 'インコネル625');
insert into material(materialId, materialKindId, materialName) values('haiteroiC-276', 9, 'ハステロイC-276');

