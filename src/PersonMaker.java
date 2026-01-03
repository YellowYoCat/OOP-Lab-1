import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PersonMaker {
    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public void run() throws IOException {
        Person[] people = new Person[50];
        int amountOfPeople = 0;
        boolean running = true;
        while (running) {
            String name = getStringInput("Enter the name");

            String prefix = getStringInput("Enter the prefix (Mr, Mrs, Ms, Miss, Dr)");

            int age = getAgeInput("Enter the age");

            String suffix = getStringInput("Enter Suffix (Jr, II, III)");
            people[amountOfPeople++] = new Person(prefix, name, suffix, age);
            for (int i = 0; i < amountOfPeople; i++) {
                System.out.println(people[i]);
            }

            if (getStringInput("would you like exit (please enter exit or continue)").toLowerCase().equals("exit")){
                running = false;
            }
            if (getStringInput("you really want ot continue? Enter Yes if you do.").toLowerCase().equals("Yes")){
                running = true;
            }
        }

    }

    private int getAgeInput( String request) throws IOException{
        int response = -1;
        do {
            try {
                String responseS = getStringInput(request);
                response = Integer.parseInt(responseS);
            } catch (NumberFormatException n) {
                System.out.println("You entered an invalid number");
            }
        }while (response == -1);

        return response;
    }

    private String getStringInput(String request) throws IOException {

        String response = null;
        do{
            System.out.println(request);
            response = br.readLine();
        }while (response.isBlank());

        return response;

    }


}
