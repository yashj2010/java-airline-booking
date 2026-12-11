# Java Airline Booking System

A console-based airline reservation system built in BlueJ for a school computer science project. Passengers can search for journeys, select seats, and cancel bookings. The admin menu manages aircraft and journeys and checks for scheduling conflicts. Gson saves and loads passengers, aircraft, and journeys from a JSON file.

## Run in BlueJ

1. Open this folder as a BlueJ project.
2. Download the [Gson 2.9.1 JAR](https://repo.maven.apache.org/maven2/com/google/code/gson/gson/2.9.1/gson-2.9.1.jar). Add it in BlueJ through **Tools → Preferences → Libraries → Add File**, then restart BlueJ if prompted.
3. Copy `data.example.json` to `data.json` in this folder to load the fictional demo records.
4. Compile the project and run `finalCode.main(String[] args)`.

For a demo, log in as `avery@example.com` with the fictional password `demo-pass-2026`, then search for Mumbai to Delhi. Both demo flights are dated `15/01/2027`.

## Run from a terminal

Save the Gson JAR in this folder and run these commands from the project directory in Windows PowerShell:

```powershell
Copy-Item data.example.json data.json
javac -cp gson-2.9.1.jar finalCode.java Person.java Plane.java Journey.java Seat.java
java -cp ".;gson-2.9.1.jar" finalCode
```

On macOS or Linux, use `cp data.example.json data.json` and replace the semicolon in the runtime classpath with a colon.

## Source files

- `finalCode.java` handles menus, flight search and sorting, reservation workflows, schedule checks, and JSON persistence.
- `Person.java`, `Plane.java`, `Journey.java`, and `Seat.java` define the data model.
- `data.example.json` contains fictional records. The program stores any changes in `data.json`.

The original classroom app stores passwords in plain text. Use fictional credentials when testing. The original seat map is stored per aircraft, so journeys using the same aircraft share its seat availability.
