package de.htw_berlin.fb4.calculator;
import org.apache.commons.cli.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The App class serves as the entry point for a command-line based calculator application.
 * It processes command-line arguments to perform basic arithmetic operations such as addition,
 * subtraction, multiplication, and division.
 *
 * The class utilizes Apache Commons CLI for parsing command-line arguments and SLF4J for logging.
 * It interacts with the Calculator class to perform the specified operations.
 *
 * Usage:
 * - Arguments must include the operation to perform ("op") and the two numbers ("a" and "b").
 * - Supported operations are add, sub, mul, and div.
 * - Help information is displayed if arguments are incomplete or invalid.
 *
 * @AI
 */
public class App {
    private static final Logger logger =
            LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        Options options = new Options();
        options.addOption("op", true, "Operation: add, sub, mul, div");
        options.addOption("a", true, "First number");
        options.addOption("b", true, "Second number");
        CommandLineParser parser = new DefaultParser();


        try {
            CommandLine cmd = parser.parse(options, args);

            if (cmd.hasOption("h") || !cmd.hasOption("op") || !cmd.hasOption("a") || !cmd.hasOption("b")) {
                System.out.println("Benutzung des Calculators:");
                System.out.println("  -op <Operation>  Operationen: add, sub, mul, div");
                System.out.println("  -a <Zahl>        Erste Zahl");
                System.out.println("  -b <Zahl>        Zweite Zahl");
                System.out.println("Beispiel: -op add -a 5 -b 3");
                return;
            }


            String operation = cmd.getOptionValue("op");
            double a = Double.parseDouble(cmd.getOptionValue("a"));
            double b = Double.parseDouble(cmd.getOptionValue("b"));
            double result;
            switch (operation) {
                case "add":
                    result = calculator.add(a, b);
                    break;
                case "sub":
                    result = calculator.subtract(a, b);
                    break;
                case "mul":
                    result = calculator.multiply(a, b);
                    break;
                case "div":
                    result = calculator.divide(a, b);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operation: " + operation);
            }
            logger.info("Result: {}", result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            HelpFormatter formatter = new HelpFormatter();
            formatter.printHelp("calculator", options);
        }
    }
}