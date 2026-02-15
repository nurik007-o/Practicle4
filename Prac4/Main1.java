package Prac4;
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DocumentCreator creator = null;

        System.out.println("Enter document type (Report, Resume, Letter, Invoice):");
        String userInput = scanner.nextLine();

        switch (userInput.toLowerCase()) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator(); // [cite: 25]
                break;
            default:
                System.out.println("Unknown document type.");
                return;
        }

        Document doc = creator.createDocument();
        doc.open();

        scanner.close();
    }
}
