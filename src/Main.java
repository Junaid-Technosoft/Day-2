import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        // Character datatype can store only a single character, and it should be represented in single quotes because double quotes represent a string
        char A = 'a';
        //char B = 'qa'; //INVALID (Only single character is allowed)
        //char C = "a"; //INVALID (single quotes are used to represent a character)

        byte a = -128;

        // Primitive
        int age = 20;

        // Reference
        String name = "Ahmed";


        int x;
        //because it is a local variable here so Java wont assign it a default value here.
        //But if this would be afield/class variable, it should have some default value automatically given by Java
        //System.out.println(x);  //INVALID


        Integer obj = 2;
        int y = obj; //Unboxing (behind the scene it does obj.intValue())


        int z = 9;
        Integer obj1 = z; //Autoboxing (behind the scenes it does Integer.valueOf(z))


        LocalDate today = LocalDate.now();

        System.out.println(today);

        LocalTime time = LocalTime.now();
        System.out.println(time);
        System.out.println(time.getHour());
        System.out.println(time.getMinute());
        System.out.println(time.plusHours(2));
        System.out.println("======================================");

        LocalDate date = LocalDate.of(2026, 5, 13);

        System.out.println(date);
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate =
                date.format(formatter);

        System.out.println("Formatted date: " + formattedDate);
        System.out.println(date.getDayOfMonth());
        System.out.println(date.getMonth());
        System.out.println(date.getYear());
        System.out.println(date.plusYears(2));
        System.out.println(date.minusDays(13));


        System.out.println("======================================");
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        LocalDateTime dt = LocalDateTime.of(2026, 5, 13, 10, 30);
        System.out.println(dt);

        LocalDate myBirthday = LocalDate.of(2004, 3, 5);
        LocalDate rightNow = LocalDate.now();
        Period myAge = Period.between(myBirthday, rightNow);
        System.out.println(myAge);



        LocalDateTime myBirthdayTime =
                LocalDateTime.of(2004, 3, 5, 10, 30);

        LocalDateTime rightNowTime = LocalDateTime.now();

        Duration duration =
                Duration.between(myBirthdayTime, rightNowTime);

        System.out.println(duration);




        //========= EXCEPTION HANDLING =========
        try {

            int abc = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero");
        }

        try{

            manualException();
        } catch (Exception e){
            System.out.println("Caught Exception in main method");
        }
        finally{
            System.out.println("Inside finally");
        }


        System.out.println("Program continues...");
    }

    public static void manualException() throws Exception{
        throw new Exception();
    }
}