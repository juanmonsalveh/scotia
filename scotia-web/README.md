# ScotiaWeb
The objective of this project is serve a front that is going to be connected to an springboot app as back end; send fix messages and receive them back processed as Trade Messages


## Business

- When deployed the back (configured for port 8080) this project will be able to connect via socket. 
- To stablish connection, click on Connect, you will see in the console logs the connection is stablished.
- You will also have an input field, where you will introduce the fix message in plain texts as shown in this example:

```
17=TRD001\u00011=ACC100\u000148=US0378331005\u000122=ISIN\u000132=100\u00016=189.45\u00018=BUY
```

Then you will be able to check in the api its being processed, transformed  and then you will see in the logs when you receive the transformed file, as shown:

```
<<< MESSAGE
content-length:173
message-id:bca21cc0-37a2-cd38-dab3-bdf32aee7926-0
subscription:sub-0
content-type:application/json
destination:/topic/trades
content-length:173
```

## Running the project

This project was generated using [Angular CLI](https://github.com/angular/angular-cli) version 20.1.4.

### Development server

To start a local development server, run:

```
ng serve
or
npm start
```

Once the server is running, open your browser and navigate to `http://localhost:4200/`.

