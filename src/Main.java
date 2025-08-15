import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> votes = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Votos:");
        
        // Simulated input for votes
        String[] inputVotes = {
            "Candidato A 1",
            "Candidato A 1",
            "Candidato B 1",
            "Candidato C 1",
            "Candidato A 1",
            "Candidato C 1",
            "Candidato B 1",
            "Candidato B 1",
            "Candidato A 1",
            "Candidato A 1"
        };

        for (String voteEntry : inputVotes) {
            String[] parts = voteEntry.split(" ");
            if (parts.length == 3 && parts[2].equals("1")) {
                String candidateName = parts[0] + " " + parts[1]; 
                String candidateForTally = parts[0] + " " + parts[1];
                votes.put(candidateForTally, votes.getOrDefault(candidateForTally, 0) + 1);
                System.out.println("Voto registrado para " + candidateName);
            } else {
                System.out.println("Voto rechazado: Formato incorrecto o identificador no válido para: " + voteEntry);
            }
        }

        System.out.println(" Escrutinio");
        votes.entrySet()
             .stream()
             .sorted(Map.Entry.comparingByKey())
             .forEach(entry -> System.out.println(entry.getKey() + "," + entry.getValue()));

        scanner.close();
    }
}