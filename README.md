# Scotia


You are seeing 2 projects:
- Scotia web :  front made in angular. Sends fix messages receives processed TradeMessages  
- Trade Message Dispatcher: back made in java. Receives Fix messages, process them and send TradeMessages to kafka and front.

They communicate via socket.

## Usage
When deployed both projects, 
- Click on connect to stablish communication
- Once connected you will see the table, and 'disconnect' and 'send fix message' buttons enabled
- Fill the fix messages in the input field and send them
- Once processed you will see their processed versions added to the table

## Requirements
- Scotia web:
```
Node v 22
```
- Trade Message Dispatcher:
```
Java V 21
```
## Running the projects

- Scotia web:
```
ng serve
or
npm start
```
- Trade Message Dispatcher:
```
mvn clean package
java -jar target/TradeMessageDispatcher-0.0.1-SNAPSHOT.jar
```

## Notes
For more details you can look at their Readme files
