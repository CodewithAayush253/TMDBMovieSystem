import okhttp3.*;
import org.json.*;

import java.util.concurrent.TimeUnit;

public class TMDBService {

    private static final String API_KEY = "fb7b4e030c45d341373522923c51b0d9";

    public static String getMovieRecommendations(String genre) {

        try {
            int genreId = getGenreId(genre);

            if (genreId == -1) {
                return "Invalid genre. Try: Action, Comedy, Drama, Horror, Romance";
            }

            String url = "https://api.themoviedb.org/3/discover/movie"
                    + "?api_key=" + API_KEY
                    + "&with_genres=" + genreId
                    + "&sort_by=popularity.desc";

            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();

            Request request = new Request.Builder()
                    .url(url)
                    .get()
                    .build();

            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()) {
                return "API Error: " + response.code();
            }

            String responseBody = response.body().string();
            JSONObject json = new JSONObject(responseBody);
            JSONArray results = json.getJSONArray("results");

            StringBuilder output = new StringBuilder("🎬 Recommended Movies:\n\n");

            for (int i = 0; i < Math.min(5, results.length()); i++) {
                JSONObject movie = results.getJSONObject(i);
                output.append(i + 1)
                        .append(". ")
                        .append(movie.getString("title"))
                        .append("\n⭐ Rating: ")
                        .append(movie.getDouble("vote_average"))
                        .append("\n\n");
            }

            return output.toString();

        } catch (Exception e) {
            return "Error fetching movies: " + e.getMessage();
        }
    }

    private static int getGenreId(String genre) {
        genre = genre.toLowerCase();

        switch (genre) {
            case "action": return 28;
            case "comedy": return 35;
            case "drama": return 18;
            case "horror": return 27;
            case "romance": return 10749;
            case "thriller": return 53;
            case "animation": return 16;
            default: return -1;
        }
    }
}
