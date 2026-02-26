# bowling-scoresheet
Calculating a running score for a bowler, broken down by frame.

This will return a list of scores for each completed frame of bowling.
If the score cannot yet be calculated, `null` will be returned as a placeholder in the list.
If the input is invalid, an `IllegalArgumentException` will be thrown.

## How to run

### Option 1: Command Line
1. Run `mvn clean package`
2. Verify those unit tests pass: `mvn test`
3. To send in your own input: `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="3 / 4 4 8 0 0"`
4. Copy/paste more options from the list below

### Option 2: Add your own unit test inputs and see the results
1. Navigate to `BowlingScoresheetTest.kt`
2. Update the `addYourOwnTests` test (this specific test will println the result)
3. Run `mvn test`
4. Verify your output; invalid input will throw an exception

## Expected output
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="4 5 X 8"`
  - [9, null, null]
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="4 5 X 8 1"`
  - [9, 19, 9]
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="3 / 4 4 8 0 0"`
  - [14, 8, 8, null]
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="X X X X X X X X X X X X"` 
  - [30, 30, 30, 30, 30, 30, 30, 30, 30, 30]
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="X X 4 2"`
  - [24, 16, 6]
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="12 2 3"`
  - java.lang.IllegalArgumentException: Invalid input: 12
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="X X X X X X X X X X X X X"`
  - java.lang.IllegalArgumentException: Invalid input; more than 10 frames
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="1 X 2 3"`
  - java.lang.IllegalArgumentException: Invalid input; strike thrown on second roll of frame
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="1 e 2 3"`
  - java.lang.IllegalArgumentException: Invalid input: e
- `mvn exec:java -Dexec.mainClass="com.kbanks.app.AppKt" -Dexec.args="5 6 1 2"`
  - java.lang.IllegalArgumentException: Invalid input for frame 1: score of 11 should be less than 10