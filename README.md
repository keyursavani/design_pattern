(1) isolation :- controls the visibility of changes made by one transaction to other transaction 

(2) OAuth2.0 :- OAuth 2.0 is an authorization framework that allows applications to obtain limited access to user accounts on an HTTP service (like Google, Facebook, or your own API) without sharing the user's password.
-> A protocol to authorize third-party apps to access user data.
-> A framework (set of rules/protocols) that allows secure authorization of users/applications without sharing passwords.
-> Think of OAuth2 as the passport system (rules, process, control), and the token (like JWT or Bearer) is the visa/stamp you get after going through the process. You use that token to prove your identity when accessing resources (like APIs).
-> It is a framework that defines how tokens are issued, validated, and used to grant access.


(3) A Bearer :- token is the actual token issued by the authorization server in OAuth2. The client "bears" this token to authenticate itself when making requests.
-> A way of sending any token (JWT, opaque, etc.) in an HTTP request:

(4) Token :- A data object (like JWT or Bearer token) that is issued as part of the OAuth2 flow to represent a user's/session's access.
-> Tokens (like JWT or Bearer) are used within the OAuth2 framework.

(5) JWT :- A token format used to carry authentication data(Header.Payload.Signature).

-> JWT is a token format.
-> Bearer is a token delivery method (used in HTTP headers).

-> JWT: What the token looks like (and what’s inside).
-> Bearer: How the token is passed to the server.


(6) repeatable read -> it ansure that, if a transaction read same data multiple times, it will see the same data throught out the transaction even if other transaction modify the data, this                           way it will prevent the dirty(uncommitted) read and non-repeatable read it does not prevent the phontum read


(7) Propagation.required :- join an existing transaction or create a new one if not exist (when you want everything is fall or everything is success in nested transaction scenario (one transaction inside another transaction)) ex - placeAnOrder--> saveOrder and updateInventoryTable
log message - Participating in existing transaction


(8) Propagation.required_new : Always create a new transaction, suspending if any existing (In such case when irrespective of failure or success on the existing transaction you must want to execute your things then you can go for required_new propagation 
ex - placeAnOrder (required) --> saveOrder(required) and updateInventoryTable(required) and logAuditDetails(required_new)
log message - Suspending current transaction (after completion Resuming suspended transaction after completion of inner transaction)

(9) Propagation.mandatory : Require an existing transaction, if nothing found it will throw exception (if fail inside transaction then it will not make any impact on outer transaction (you just execute me as part of your code if there is some failure in my code i don't impact to you, you just take me with you))
exception -> illegal Transaction State Exception

(10) Propagation.never : Ensure the method will run without transaction, throw an exception if found any
ex - processOrder (Method) -> placeOrder (Transaction) and sendNotification(never)

(11) Propagation.not_supported : Execute method without transaction, suspending any active transaction
ex - placeAnOrder (required) --> saveOrder(required) and updateInventoryTable(required) and recomdationProduct(not_supported)

(12) Propagation.supports : Supports if there is any active transaction, if not execute without transaction
ex - placeAnOrder (required) --> saveOrder(required) and updateInventoryTable(required) and fetchCustomerDetails(supports)

(13) Propagation.nested : Execute within a nested transaction, allowing nested transaction to rollback independently if there is any exception or error without impacting outer transaction 
ex - placeAnOrder (required) --> saveOrder(required) and updateInventoryTable(required) and logAuditDetails(nested)

(14) What is kafka : Apache Kafka is an open-source distributed event streaming(creating & processing real time stream) platform
-> Developed by LinkedIn in 2011 now comes under Apache Software Foundation
