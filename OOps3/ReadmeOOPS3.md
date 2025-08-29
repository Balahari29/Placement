creating interface

* BankInterface nu oru interface create pani athula 4 method create pani override panna porom matha class la.
* createAccount method la account holder name , initialdeposit ah user ta erunthu get panrom.
* Next deposit la double la vangurom ethuku na paisa la kuda deposit panrathukaga.
* withdraw deposit atha throws exception vachu create panrom Yethukaga na suppose amount erukuratha vida athigama eduka kulla insufficient amount nu error display panna.
* last ah user details display panna displaydetails method.



 User class:

* abstract use pani na user class create panran athula 4 instace variable create panran user details vanga.
* accountHoldeername,accountnumber,balance,and usercount. usercount vachu tha na accountnumber consecutive ah tharan accountno start 1001 la erunthu 1005 varaikum 5 user la matum tha ethula account la create panna mudiyum.
* epaiyum pola getter accountholdername , accountnumber, aprm balance ku matum setter uhm create panran yen na user deposit or withdraw panna kula na change pananum balance ah.



regularaccount class:

* regularaccount ethuku create panrom na user choose panna regularaccount ah create panarangala ela premiumaccount apidi regularaccount choose panna thuku aprm create panrathuku tha entha cls. ethula user and bankinterface aah implement panrom.
* static final  la Min\_Balance nu variable nu create pani 1612nu value tharan.
* epaiyum pola constructor create pannitu athula superkeyword la name,initialdeposit pass panrom.
* aduthu nama interface la erunthu override panrom createAccount aprm deposit la panra amount aah balance oda add panirom,next withdraw la balance vida athigama erunthalo and min\_Balance thaviruthu withdraw panra mari oru if - else condition la potu withdraw method.
* displaydetails la user oda balance aah displaypanrom.



Premiumaccount class:

* regularaccount class create panna mariye ana ethula regularaccount yaiye extend panni withdraw method ah override panitu puthusa getbonus nu oru method create panrom premium account rathunala oru 187rs bonus ah creadit agura mari.



BankManager class:

* bankManager nu oru cls create pani user kudukura choices yaiyum avanga account number yaiyum validate panrom.
* User cls vachu users nu oru array create panrom 5 users tha account create panra mari size tharom.
* aduthu user cls vachu getuseraccnumber ah  method use pani validate panrom withdraw ,deposit balance paka avanga accnumber type pannakulla
* handleuseroptions nu oru method create pani athula choices ah validate panrom epidi na try catch use pani athula ulla switch use panrom.
* case 1 la user account create panrom athula name ,deposit ,regular or premium ah nu vangi antha accnumber store panrom .
* next deposit , withdraw , balance check pana kulla nama create panna po accnumber display agirukum atha nama use pani the entha 3 option num access panna mudiyura mari adutha 3 cases create panirukan.



Transactionutils class

* ethula rendu method create panrom printLIne athu ethukuna last la print panna next isvalid amount nu onu create pani kudukura amount 0 ku mela eruka nu check panrom.





BankAppMain classs:

* main method la oru while use pani sysout la entha options nu kuduthu athoda num ah kila choices nu scanner la vangi .
* already nama antha choices ah validate panna bankmanager cls la handleuseroption method erukurathu nala nama bankmanger cls vachu call panirom choices yaium scanner yaiyum pass panirom. 



