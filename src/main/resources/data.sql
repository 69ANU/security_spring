insert into user_details(id,birth_date, name)
values(1001, current_date(), 'ANU');

insert into user_details(id,birth_date, name)
values(1002, current_date(), 'Ramu');

insert into user_details(id,birth_date, name)
values(1003, current_date(), 'Raju');


insert into post(id, description,user_id)
values(2003, 'I want to learn AWS', 1001);

insert into post(id, description,user_id)
values(2004, 'I want to learn DevOps', 1001);

insert into post(id, description,user_id)
values(2002, 'I want to learn Java', 1001);

insert into post(id, description,user_id)
values(2005, 'I want to learn AWS cetrified', 1002);

insert into post(id, description,user_id)
values(2006, 'I want to learn Multicolud', 1002);
