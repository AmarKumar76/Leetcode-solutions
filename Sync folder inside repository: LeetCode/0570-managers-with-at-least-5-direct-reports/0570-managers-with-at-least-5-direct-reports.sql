# Write your MySQL query statement below
select e.name from Employee e join Employee m ON e.id = m.managerId group by m.managerId  ,e.name having count(*)>=5