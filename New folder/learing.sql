create or replace procedure demo(
id in number,
name out varchar2,
col out varchar2
)
is
begin
select bname,color into name,col  from boat1238 where bid=id;
end demo;
/
