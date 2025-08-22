import java.io.*;

// Custom Exception for invalid rows
class InvalidProductDataException extends Exception {
    public InvalidProductDataException(String message) {
        super(message);
    }
}

public class FileProcessingTask5 {
    public static void main(String[] args) {
        BufferedReader reader = null;
        try {
           
            reader = new BufferedReader(new FileReader("Book1.csv"));
            String line;
            int row = 0;

            while ((line = reader.readLine()) != null) {
                row++;
                
                if (row == 1) continue;

                try {
                    String[] parts = line.split(",");

                 
                    if (parts.length != 2) {
                        throw new InvalidProductDataException("Invalid row format at line " + row + ": " + line);
                    }

                    String name = parts[0].trim();
                    double price = Double.parseDouble(parts[1].trim());

                    System.out.println("Product: " + name + ", Price: " + price);

                } catch (NumberFormatException e) {
                    System.err.println("Invalid price format at line " + row + ": " + line);
                } catch (InvalidProductDataException e) {
                    System.err.println(" Custom Exception: " + e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println(" File not found. Please check the file path.");
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed successfully.");
                }
            } catch (IOException e) {
                System.err.println(" Error while closing the file.");
            }
        }
    }
}
