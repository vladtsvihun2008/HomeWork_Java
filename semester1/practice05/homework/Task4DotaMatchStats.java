package semester1.practice05.homework;

public class Task4DotaMatchStats {
    public static void main(String[] args) {
        String[] heroes = {
            "Pudge",
            "Invoker",
            "Juggernaut",
            "Crystal Maiden",
            "Earthshaker"
        };
        int[] kills = {8, 12, 10, 2, 4};
        int[] deaths = {6, 3, 2, 9, 5};
        int[] assists = {14, 9, 8, 18, 16};
        int[] netWorth = {14500, 21200, 24800, 9800, 12300};

        double[] kdaRatios = new double[heroes.length];
        int totalKills = 0;
        int totalNetWorth = 0;
        int mvp = 0;

        for (int i = 0; i < heroes.length; i++) {
            totalKills += kills[i];
            totalNetWorth += netWorth[i];
            int d = deaths[i] == 0 ? 1 : deaths[i];
            kdaRatios[i] = (double) (kills[i] + assists[i]) / d;
            if (kdaRatios[i] > kdaRatios[mvp]) {
                mvp = i;
            }
        }

        System.out.println("DOTA 2 - POST MATCH REPORT\n");
        for (int i = 0; i < heroes.length; i++) {
            double killParticipation = (double) (kills[i] + assists[i]) / totalKills * 100;
            System.out.println("Герой: " + heroes[i]);
            System.out.println("K/D/A: " + kills[i] + "/" + deaths[i] + "/" + assists[i]);
            System.out.println("Net Worth: " + netWorth[i]);
            System.out.printf("KDA: %.2f%n", kdaRatios[i]);
            System.out.printf("Kill Participation: %.1f%%%n%n", killParticipation);
        }

        System.out.println("Загальні вбивства команди: " + totalKills);
        System.out.println("Загальний Net Worth: " + totalNetWorth);
        System.out.printf("MVP: %s з KDA %.2f%n", heroes[mvp], kdaRatios[mvp]);
    }
}
