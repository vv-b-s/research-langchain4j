# research-langchain4j

This project uses Quarkus, to implement Agentic AI flow for generating extensive reports.
The project uses the combination of three AI agents:

- **Planner** - generates the steps needed for the research to be conducted.
- **Research agent** - a smarter agent that takes the data from the planner and conducts a research, following the steps in the plan, and using the provided tool set.
- **Synthesizer** - takes the findings from the research agent and makes a more readable summary.

When the synthesizer completes its work, the output is passed to Nano Banana image generator, through REST to generate
an easy-to-understand infographic, that is to be displayed to the user as a result.

## Running the application in dev mode

> Running the application is pretty straight forward, just follow the instructions below.
Before you do, though, there is only one environment variable you need to set:
>
> `GOOGLE_AI_KEY=<your_google_ai_key>`
> If you are lacking your google ai key, please make sure to generate one in Google AI studio.
> Also keep in mind that for this project you will need to enable billing for your Google AI account, due to the free tier limitations.
> If you have not used Google AI studio before, you should be eligible for $300 credits for free.

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Hitting the researcher endpoint
Once the application is up and running you can do an extensive research on a topic of your desire, 
by simply calling this GET request:

```curl
curl --location 'http://localhost:8080/research-assistant?topic=%22cookies%22'
```
> TIP: Feel free to change the "cookie" topic to anything else, that is more productive.