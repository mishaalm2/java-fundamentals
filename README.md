# java-fundamentals

My first Java programs, grouped by topic. Each file runs on its own unless the folder says otherwise.

## basics

Variables, input and output.

| File | What it does |
|---|---|
| [`VariableTypes.java`](basics/VariableTypes.java) | Shows the main data types, casting and assignment operators |
| [`StudentGrades.java`](basics/StudentGrades.java) | Calculates the average of three subjects |
| [`HelloWorld.java`](basics/HelloWorld.java) | Prints hello world |
| [`DollarAmount.java`](basics/DollarAmount.java) | Stores and prints an amount of dollars |
| [`StudentStatusInput.java`](basics/StudentStatusInput.java) | Reads a name and says if the user is a student |
| [`AgeAndColorInput.java`](basics/AgeAndColorInput.java) | Reads an age and a favorite color |
| [`RectangleArea.java`](basics/RectangleArea.java) | Calculates the area of a rectangle from user input |
| [`StoryBuilder.java`](basics/StoryBuilder.java) | Builds a funny zoo story from the words you type |
| [`ShoppingTotal.java`](basics/ShoppingTotal.java) | Calculates the total price of an item and quantity |
| [`RandomNumbers.java`](basics/RandomNumbers.java) | Generates random numbers and flips a coin |
| [`HypotenuseCalculator.java`](basics/HypotenuseCalculator.java) | Finds the hypotenuse of a right triangle |
| [`CompoundInterest.java`](basics/CompoundInterest.java) | Calculates compound interest over the years |
| [`StringMethods.java`](basics/StringMethods.java) | Tries the common String methods |
| [`DepositReceipt.java`](basics/DepositReceipt.java) | Reads client details and prints a deposit message |
| [`ProfilePrinter.java`](basics/ProfilePrinter.java) | Prints a small personal profile |
| [`LicensePlateBuilder.java`](basics/LicensePlateBuilder.java) | Builds a car plate from letters, numbers and a price |

## conditions

if, else and switch.

| File | What it does |
|---|---|
| [`WeatherAndPassCheck.java`](conditions/WeatherAndPassCheck.java) | Combines conditions and checks if a mark is a pass |
| [`NumberClassifier.java`](conditions/NumberClassifier.java) | Says if a number is zero, single-digit or bigger |
| [`NumberAndWeekdayClassifier.java`](conditions/NumberAndWeekdayClassifier.java) | Classifies a number or tells weekday from weekend |
| [`PositiveEvenCheck.java`](conditions/PositiveEvenCheck.java) | Checks if a number is positive and even |
| [`GradePassFail.java`](conditions/GradePassFail.java) | Uses a switch to show pass or fail for a letter grade |
| [`TemperatureLabel.java`](conditions/TemperatureLabel.java) | Labels a temperature as hot, cold or moderate |
| [`AgeGroupChecker.java`](conditions/AgeGroupChecker.java) | Greets the user and finds the age group |
| [`NameAndStudentCheck.java`](conditions/NameAndStudentCheck.java) | Handles an empty name and a student flag |
| [`TicketDiscount.java`](conditions/TicketDiscount.java) | Applies nested student and senior discounts to a ticket |
| [`StoreDiscount.java`](conditions/StoreDiscount.java) | Gives students 50% off a ticket price |
| [`CafeDiscount.java`](conditions/CafeDiscount.java) | Calculates the cafe price for students and professors |
| [`AgeGroupGreeting.java`](conditions/AgeGroupGreeting.java) | Greets the user and says child, teen or adult |

## loops

while, do-while and for.

| File | What it does |
|---|---|
| [`LoopPatterns.java`](loops/LoopPatterns.java) | Even numbers, sums, times tables and a number triangle |
| [`CheckoutChange.java`](loops/CheckoutChange.java) | Adds item prices and calculates the change |
| [`CountingLoop.java`](loops/CountingLoop.java) | Counts with a loop |
| [`RocketCountdown.java`](loops/RocketCountdown.java) | Counts down with a delay |

## arrays

Arrays and ArrayList.

| File | What it does |
|---|---|
| [`SumOfArray.java`](arrays/SumOfArray.java) | Adds all numbers the user enters |
| [`NumberGrid.java`](arrays/NumberGrid.java) | Prints a 3x3 grid of numbers |
| [`LetterGrid.java`](arrays/LetterGrid.java) | Prints a 3x3 grid of letters |
| [`SumUserNumbers.java`](arrays/SumUserNumbers.java) | Reads an array size, fills it and prints the sum |
| [`ArrayIncrement.java`](arrays/ArrayIncrement.java) | Adds a fixed value to every array element |
| [`ReverseArray.java`](arrays/ReverseArray.java) | Prints an array in reverse order |
| [`PriceDiscount.java`](arrays/PriceDiscount.java) | Applies a discount to each price |
| [`CarList.java`](arrays/CarList.java) | Adds, removes and replaces cars in a Vector |
| [`NameList.java`](arrays/NameList.java) | Stores names in an ArrayList |
| [`NameListEditing.java`](arrays/NameListEditing.java) | Edits items inside an ArrayList |
| [`SumOf2DArray.java`](arrays/SumOf2DArray.java) | Adds every number in a 2D array |
| [`ArrayRowLengths.java`](arrays/ArrayRowLengths.java) | Prints the row and column counts of a 2D array |
| [`MinMaxFinder.java`](arrays/MinMaxFinder.java) | Finds the smallest and largest array values |
| [`ArrayStatistics.java`](arrays/ArrayStatistics.java) | Average, min, max, mode and linear search |
| [`MinMaxFromInput.java`](arrays/MinMaxFromInput.java) | Finds min and max from user input |

## recursion

Methods that call themselves.

| File | What it does |
|---|---|
| [`RepeatStatement.java`](recursion/RepeatStatement.java) | Repeats a message n times |
| [`PrintRange.java`](recursion/PrintRange.java) | Prints a range of numbers |
| [`FactorialCalculator.java`](recursion/FactorialCalculator.java) | Calculates a factorial |
| [`RecursionBasics.java`](recursion/RecursionBasics.java) | Repeat, factorial and range in one program |
| [`EvenSumRecursion.java`](recursion/EvenSumRecursion.java) | Adds the even numbers from n down to 0 |
| [`RecursionSum.java`](recursion/RecursionSum.java) | Adds the numbers from n down to 1 |

## methods

Reusable methods.

| File | What it does |
|---|---|
| [`AdvancedCalculator.java`](methods/AdvancedCalculator.java) | Menu calculator with power and square root |
| [`EnumsAndOverloading.java`](methods/EnumsAndOverloading.java) | Enums, dollar formatting and overloaded averages |
| [`DataProcessor.java`](methods/DataProcessor.java) | Converts numbers between bases and tests characters |
| [`DataProcessorTest.java`](methods/DataProcessorTest.java) | Runs every DataProcessor method |

## lambdas-and-streams

Functional interfaces, lambdas and streams.

| File | What it does |
|---|---|
| [`MathCalculation.java`](lambdas-and-streams/MathCalculation.java) | Functional interface for a math operation |
| [`MathEquations.java`](lambdas-and-streams/MathEquations.java) | Runs math operations with lambdas |
| [`MathOperation.java`](lambdas-and-streams/MathOperation.java) | Functional interface for two numbers |
| [`LambdaMath.java`](lambdas-and-streams/LambdaMath.java) | Passes lambdas into a method |
| [`LambdaOperations.java`](lambdas-and-streams/LambdaOperations.java) | Filters and prints values with a stream |
| [`StudentScores.java`](lambdas-and-streams/StudentScores.java) | Processes student scores with a stream |
| [`StepCounterStats.java`](lambdas-and-streams/StepCounterStats.java) | Calculates fitness step statistics with streams |

## generics-and-collections

Generics, stack and queue.

| File | What it does |
|---|---|
| [`Box.java`](generics-and-collections/Box.java) | Generic class that holds one item |
| [`PricedProduct.java`](generics-and-collections/PricedProduct.java) | Generic class with an item and a price |
| [`PricedProductDemo.java`](generics-and-collections/PricedProductDemo.java) | Uses PricedProduct for a store and a cinema |
| [`GameStack.java`](generics-and-collections/GameStack.java) | Pushes game names on a Stack |
| [`CustomerQueue.java`](generics-and-collections/CustomerQueue.java) | Adds and removes customers in a Queue |

## aws-lambda

A function for AWS Lambda. It needs the aws-lambda-java-core library.

| File | What it does |
|---|---|
| [`DiceRoller.java`](aws-lambda/DiceRoller.java) | Rolls a dice and returns the result as JSON |

## How to run

Open a folder in the terminal, then:

```
javac *.java
java ClassName
```
