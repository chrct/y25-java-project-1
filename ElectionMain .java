package Package.com.klu.era.model ;

import java.io.*;
import java.util.*;

public class ElectionMain {

    public static void main(String[] args) {

        File file = new File(
            "C:\\Users\\chrct\\OneDrive\\Desktop\\ECLIPSE IDE JAVA RAM CHARAN\\javaproject"
        );

        Scanner sc = new Scanner(System.in);

        try {

            if (file.exists())
                file.delete();
            file.createNewFile();

            List<BoothResult> boothResults = new ArrayList<>();

          
            System.out.print("Enter number of booths: ");
            int boothCount = sc.nextInt();
            sc.nextLine();

            String expectedConstituency = null;
            int expectedRegistered = -1;

            for (int i = 1; i <= boothCount; i++) {

                System.out.println("\nEnter details for Booth " + i);

                System.out.print("Booth name: ");
                String booth = sc.nextLine();

                System.out.print("Constituency: ");
                String constituency = sc.nextLine();

                System.out.print("Registered voters: ");
                int registered = sc.nextInt();

               
                if (expectedConstituency == null)
                    expectedConstituency = constituency;
                else if (!expectedConstituency.equals(constituency)) {
                    System.out.println("❌ Constituency mismatch");
                    i--;
                    sc.nextLine();
                    continue;
                }

              
                if (expectedRegistered == -1)
                    expectedRegistered = registered;
                else if (expectedRegistered != registered) {
                    System.out.println("❌ Registered voters mismatch");
                    i--;
                    sc.nextLine();
                    continue;
                }

                System.out.print("Enter number of parties in this booth: ");
                int partyCount = sc.nextInt();

                int totalVotes = 0;
                List<BoothResult> tempResults = new ArrayList<>();

                for (int p = 1; p <= partyCount; p++) {

                    sc.nextLine();
                    System.out.print("Party " + p + " name: ");
                    String party = sc.nextLine();

                    System.out.print("Votes for " + party + ": ");
                    int votes = sc.nextInt();

                    if (votes < 0) {
                        System.out.println("❌ Votes cannot be negative");
                        totalVotes = -1;
                        break;
                    }

                    totalVotes += votes;

                    tempResults.add(
                        new BoothResult(booth, constituency, party, votes, registered)
                    );
                }
                sc.nextLine();

            
             
                if (totalVotes > registered) {
                    System.out.println(
                        "❌ Error: Total votes (" + totalVotes +
                        ") cannot exceed registered voters (" + registered + ")"
                    );
                    i--;
                    continue;
                }

                boothResults.addAll(tempResults);
            }

       
            constituencysummary summary =
                new constituencysummary(expectedConstituency);

            Map<String, Integer> partyVotes = new HashMap<>();
            int grandTotalVotes = 0;

            for (BoothResult br : boothResults) {
                partyVotes.put(
                    br.getParty(),
                    partyVotes.getOrDefault(br.getParty(), 0) + br.getVotes()
                );
                summary.addVotes(br.getParty(), br.getVotes());
                grandTotalVotes += br.getVotes();
            }

            summary.computeTurnout(
                grandTotalVotes,
                expectedRegistered * boothCount
            );
            summary.determineWinner();

            String finalWinner = summary.getWinner();
            int margin = summary.getMargin();

         
            if (margin == 0 && partyVotes.size() == 2) {

                Iterator<String> it = partyVotes.keySet().iterator();
                String p1 = it.next();
                String p2 = it.next();

                System.out.println("\n⚠ Tie between " + p1 + " and " + p2);
                System.out.print("Enter 0 for " + p1 + " or 1 for " + p2 + ": ");

                int choice = sc.nextInt();
                finalWinner = (choice == 0) ? p1 : p2;
            }

        
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

                bw.write("Election Result");
                bw.newLine();
                bw.write("-------------------------");
                bw.newLine();
                bw.write("Constituency: " + expectedConstituency);
                bw.newLine();
                bw.write("Winner: " + finalWinner);
                bw.newLine();
                bw.write("Margin: " + margin);
                bw.newLine();
                bw.write("CSV Output:");
                bw.newLine();
                bw.write(summary.toCsv());
            }

          
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                System.out.println("\n--- File Content ---");
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("\nElection processing completed.");
        }
    }
}