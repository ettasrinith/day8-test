q1
prediction:
true
false
true
reason:
1)java stores same strings in stringpool so same reference  so output will be same 
2) new string create new object thwy wont point to same so wrong 
3) equals() see the content inside not reference
    
output:
true
false
true

q2)
prediction:
3.0
reason:
both variables are int so dividing them wihtout type cast give int as output but as the result is stored in double it will be saved as 3.0
 

output:
3.0


q3)

prediction:
500
500
reason:
1)assiging object to another already declared object keeps same reference as declared one change in one effects other ans is 500
2) as y has created new object it moves to new reference but doesnt have effect on x so output will be same
output:
500
500


q4)
prediction:
A
C
1
reason:
as it goes into fucntion it tries and prints A then finally block should definelty exceute before leave the fucntion so C is printed then the println fucntion in main prints 1 and we return 1 in try block 

output:
A
C
1

q5)

prediction:
L2 start
L3 start
Caught in main
Done
reason: as 5/0 is undeifned as said in class it climbs the stack until it find catch  exception block while aborted the methods so l3 end and l2 end are skipped
output:
L2 start
L3 start
Caught in main
Done



q6)
not sure


q7)

prediction:
not compile animal a has no method fetch so it doesnt compile line a.fetch() is the reason

if line deleted
prediction : 
Woof
reason: its because run polymorphism so dog object overidies the sound in method in animal

How to call fetch safely ?
Not sure


output;
java: cannot find symbol
symbol:   method fetch()
location: variable a of type Animal


part 1 done 




#PART 2

A1) BILL
1) only 200 to 400 are charged so we cant direclty multiply 
2) we can calculate average bills highest bills etc if variables is returned instead of printing in fucntion
A2
3) integer division assigned to double so we type cast (double) x/y
4) my logic gives 60. I defend 60 because it is the 2ndhighest distinct score 
5) after half the loop, every pair has already  swapped into its final position. If it ran to the end, it would swap each pair  again and  original array will be result instead of swapped one


#PART 3
1)Phone is used to identify the customer. If the phone changes after booking, the booking record will break and the same customer may look like a different person.
2) Because equals() checks the phone number, and both customers have the same phone. With == it would count 0, because the objects are different.
3)If hashCode is different for equal objects, then in a HashSet they will look like two different customers.