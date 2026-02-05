import java.util.Scanner;

public class main {

    void main() {

        double height = 1.70;
        double weight = 75;
        double BMI = weight / (height * height);


        if (BMI >= 25) {
            System.out.println("BMI: " + BMI + " Overweight");
        } else if (BMI >= 18.5) {
            System.out.println("BMI: " + BMI + " Standard weight");
        } else {
            System.out.println("BMI: " + BMI + " Underweight");
        }


        int score = 88;
        String grade;
        boolean status = true;
        String comment;

        System.out.println("STUDENT REPORT");
        if (score >= 90) {
            grade = "A";
            comment = "Excellent";
            status = true;

        } else if (score >= 80) {
            grade = "B";
            comment = "Good";
            status = true;

        } else if (score >= 70) {
            grade = "C";
            comment = "Satisfactory";
            status = true;
        } else if (score >= 60) {
            grade = "D";
            comment = "Needs improving";
            status = false;
        } else {
            grade = "F";
            comment = "Failing";
            status = false;
        }
        System.out.println("Score: " + score);
        System.out.println("Grade " + grade);
        if (status = true) {
            System.out.println("Status: PASS");
        } else {
            System.out.println("Status: FAIL");
        }
        System.out.println("Comment: " + comment);

        int partySize = 4;
        int availableSeats = 6;
        boolean hasReservation = false;
        int waitTime = 20;
        boolean restaurantFull = false;

        if ((partySize >= availableSeats) && (hasReservation || waitTime < 30) && !restaurantFull) {
            System.out.print("Table available");
            System.out.print("Est. wait:" + waitTime);

        } else {
            System.out.print("no table available");

        }

        String accessLevel;
        boolean limitedAccess = false;
        boolean guest = false;
        boolean admin = false;
        boolean superUser = false;
        boolean suspended = false;
        boolean isActive = false;
        boolean guestTimeValid = false;
        boolean isUser = false;

        if ((admin && isActive) || superUser) {
            accessLevel = "FULL ACCESS";

            if ((admin || superUser) && isActive) {
                accessLevel = "FULL ACCESS";
            } else if ((guest && guestTimeValid) || (isUser && !suspended)) {
            } else {
                accessLevel = "ACCESS DENIED";
            }

            System.out.print("admin:" + admin);
            System.out.print("admin:" + isActive);
            System.out.print("Result:" + accessLevel);


        }
        String item = "coffee";
        String size = "large";
        int quantity = 2;
        double basePrice = 0;
        double sizeMultiplier = 1.0;

        switch (item) {
            case "coffee":
                basePrice = 25.0;
                break;
            case "tea":
                basePrice = 20.0;
                break;
            case "sandwich":
                basePrice = 45.0;
                break;
            case "cake":
                basePrice = 35.0;
                break;
        }
        if (item.equals("coffee") || item.equals("tea")) {
            switch (size) {
                case "small":
                    sizeMultiplier = 1.0;
                    break;
                case "medium":
                    sizeMultiplier = 1.25;
                    break;
                case "large":
                    sizeMultiplier = 1.5;
                    break;

            }
        }
        double unitPrice = (basePrice * sizeMultiplier);
        double finalPrice = (quantity * unitPrice);

        Scanner scanner = new Scanner(System.in);
        String correctPass = "secret123";
        int maxAttempts = 3;
        int attempts = 0;
        boolean success = false;

        while (attempts < maxAttempts && !success)
            System.out.println("indtast password: ");
        String input = scanner.nextLine();
        attempts++;

        if (input.equals(correctPass)) {
            success = true;
            System.out.println("Access granted");

        } else {
            System.out.println("wrong pass");
            System.out.println("attempts left:" + (maxAttempts - attempts));

        }
        if (!success) {
            System.out.println("account locked");
        }

        for (int i = 1; i <= 30; ++i) {
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println("Fizzbuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            }else{
                System.out.println(i);
            }
        }

int[]scores={85,92,78,88,95,73,90};
int sum=0;

for (int i=0;i<scores.length;i++){
    sum+=scores[i];
}
double average = (double)sum/scores.length;
int min = scores[0];
int max = scores[0];
    for (int i = 1; i < scores.length; i++) {
        if (scores[i] < min) min = scores[i];
        if (scores[i] > max) max = scores[i];
        }

int countOver80=0;
        for (int i=0;i<scores.length;i++){
            if (scores[i]>80){
                countOver80++;
            }
        }
double total=0;
double[] prices={299.0,149.0,899.0,49.0};
    for (double price:prices){
    total +=price;
    }


    }}