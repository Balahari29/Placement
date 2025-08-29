creating a abstract class as Person then initializing 
the instance variable such as
private String -> name, department;
private int -> id;
then initializing the constructor for the instance variable to assign values Eg(Person).
next creating the getter and setter for the variables already defined.
 aprm oru abstract method showdetails create panrom.

Next class Employee atha person oda extend panitu
oru static variable create panrom employee count ku.
aduthu constructor create panitu super keyword use pani parent class access panikalam.
showdetails method aah override panrom.
aprm oru interface create panrom markable ethuku na employee ta erunthu attendance vanga 
2 method markAttendance(),calculatepresentDays()

Next class AttendanceEmployee atha employe cls oda extend pani 
oru private variable la one week ku attendance store panrathuku oru array create panrom attendanceArray.
epaiyum pola constructor initialize panitu 
interface la erukura rendu method override markattendance() method la array la 1 na present and 0 na absent nu vangurom atha calculatePresentdays() method la oru for each potu present anatha matum count pani print panrom count la.
displayattendance method create pani display panrom attendance .

Main class
scanner ku oru variable create pani na oru for loop potu munu employee kana name id department and avangloda attendance vangi evolo nal present ratha show panran enoru for loop la potu 