# Trade Message Dispatcher

The objective of this project is serve as back that is going to enable a socket to receive fix messages and return them processed as Trade Messages


## Business

When deployed its going to be configured to run on port 8080

You will find the entry point in the FixMessageController
remember we expect the fix message input in plain texts as shown in this example:

```
17=TRD001\u00011=ACC100\u000148=US0378331005\u000122=ISIN\u000132=100\u00016=189.45\u00018=BUY
```

### Implementation

- The socket was implemented following the [spring boot guides](https://spring.io/guides/gs/messaging-stomp-websocket)
- For the kafka config this is [the related doc](https://docs.spring.io/spring-kafka/reference/quick-tour.html)
- If wanting to send to a specific topic, would be requiredto add the parameter in the TradeProcessor in the following line, and double check if needed the implementation of the config
```
  kafkaTemplate.sendDefault("<add topic here>", message);
```
- Messages are sent to:
```
/topic/fix
```

- socket exposed at (path could be changed):
```
ws://localhost:8080/gs-guide-websocket
```
-


## Running the project

You can open the project and run it through your preferred IDE. Or generate the JAR and run it.

### Requirements

- Java 21
- Maven (optional, if you prefer using Maven wrapper)

### Build and Run the JAR

To build the application, run the following command from the project root:

```
mvn clean package
```

and run the generated JAR

```
java -jar target/TradeMessageDispatcher-0.0.1-SNAPSHOT.jar
```
