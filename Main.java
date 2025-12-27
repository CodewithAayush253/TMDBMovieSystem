public class Main {
    public static void main(String[] args) {

        String preference = "Action";
        String result = TMDBService.getMovieRecommendations(preference);

        System.out.println(result);
    }
}
