SELECT d.name as Department, e.name as Employee,e.Salary from Employee as e left join Department as d on e.departmentid=d.id 
where (select 
            count(DISTINCT e2.salary)
            from Employee as e2
            where e2.departmentid=e.departmentid
            AND e2.salary>e.salary)<3;

