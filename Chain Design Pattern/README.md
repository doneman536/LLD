This is chain design pattern in java.

In this pattern , 
            We create a chain of objects.
            When we send a request to the first object in the chain, 
            it checks if it can handle the request.
            if it can not handle the request, it passes the request to the next object in the chain.
            this process continues until the request is handled by an object in the chain.


Problem :- Assume a use case where the task needs to be passed on based on the some criteria taking example as Leave Request approval  where the approver dependence on the no of days applied for leave. Now to implement this in basic way , using the if and else if block to route the request to next approver , sounding like State Design Pattern (SDP is circular  it goes to next step on completion of the previous one but here it goes to next step in liner way and end at certain point even the next flow exists (Assume the manager approved the request , no need of further passing.)) Here where the CDP comes and solves issue with having an interface or abstract helping in defining their own approver logic for each case. 


ref :- https://codewitharyan.com/tech-blogs/chain-of-responsibiliy-design-pattern

Design Pattern	                 Purpose
Chain of Responsibility	Pass a request along a chain of handlers.
Strategy	                Switch behavior at runtime.
Command	                        Encapsulate an action in an object.
State	                        Manage state and transitions.
Template Method	                Define algorithm structure, defer details.
Chain of Responsibility (CoR) vs. State Design Pattern (SDP)

Factor	    Chain of Responsibility	                 State Design Pattern
Purpose	    Pass request along a chain of handlers.	         Manage an object’s behavior based on state.
Flow	    Linear (one-way chain).	                      Circular (can return to previous states).
Stopping	    Last handler in chain, or if one handles it.	 Last state in chain, or if one handles it.
Order	    Fixed order.	                              Flexible, can be reordered.
Modification	Modify by adding/removing handlers.	    Modify by changing current state or adding states.