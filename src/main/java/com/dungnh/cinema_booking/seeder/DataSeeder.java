package com.dungnh.cinema_booking.seeder;

import com.dungnh.cinema_booking.entity.Movie;
import com.dungnh.cinema_booking.entity.Showtime;
import com.dungnh.cinema_booking.repository.MovieRepository;
import com.dungnh.cinema_booking.repository.ShowtimeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    // SỐ LƯỢNG PHIM BẠN MUỐN CÓ TRONG DATABASE. Hãy thay đổi số này để test việc seed thêm!
    private final int TARGET_MOVIE_COUNT = 10;

    @Override
    public void run(String... args) throws Exception {
        long currentCount = movieRepository.count();

        if (currentCount < TARGET_MOVIE_COUNT) {
            System.out.println("🌱 Current movies: " + currentCount + ". Target: " + TARGET_MOVIE_COUNT + ". Fetching more data...");

            try {
                RestTemplate restTemplate = new RestTemplate();
                ObjectMapper objectMapper = new ObjectMapper();
                String apiUrl = "https://api.tvmaze.com/shows";
                String responseJson = restTemplate.getForObject(apiUrl, String.class);

                if (responseJson != null) {
                    JsonNode moviesArray = objectMapper.readTree(responseJson);
                    int addedCount = 0;

                    for (JsonNode node : moviesArray) {
                        // Đã đủ số lượng mục tiêu thì dừng
                        if (movieRepository.count() >= TARGET_MOVIE_COUNT) break;

                        String title = node.get("name").asText();

                        // Nếu phim chưa có trong Database thì mới lưu
                        if (!movieRepository.existsByTitle(title)) {
                            String rawSummary = node.has("summary") && !node.get("summary").isNull()
                                    ? node.get("summary").asText() : "No description.";
                            String cleanSummary = rawSummary.replaceAll("<[^>]*>", "");
                            int runtime = node.has("runtime") && !node.get("runtime").isNull() ? node.get("runtime").asInt() : 120;

                            Movie movie = Movie.builder()
                                    .title(title)
                                    .description(cleanSummary)
                                    .durationInMinutes(runtime)
                                    .build();

                            movie = movieRepository.save(movie);
                            System.out.println("✅ Saved new movie: " + movie.getTitle());
                            addedCount++;

                            // Tạo suất chiếu giả lập để test
                            createMockShowtime(movie, addedCount);
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error during seeding: " + e.getMessage());
            }
        } else {
            System.out.println("✅ Database already has " + currentCount + " movies. Seeding skipped.");
        }
    }

    private void createMockShowtime(Movie movie, int index) {
        LocalDateTime startTime;
        LocalDateTime endTime;

        if (index % 2 == 0) {
            // Phim chẵn: Suất chiếu trong QUÁ KHỨ (Đã chiếu xong cách đây 2 ngày)
            System.out.println("🕒 Creating PAST showtime for: " + movie.getTitle());
            startTime = LocalDateTime.now().minusDays(2).withHour(19).withMinute(0);
            endTime = LocalDateTime.now().minusDays(2).withHour(21).withMinute(0);
        } else {
            // Phim lẻ: Suất chiếu trong TƯƠNG LAI (Ngày mai)
            System.out.println("🚀 Creating FUTURE showtime for: " + movie.getTitle());
            startTime = LocalDateTime.now().plusDays(1).withHour(19).withMinute(0);
            endTime = LocalDateTime.now().plusDays(1).withHour(21).withMinute(0);
        }

        Showtime showtime = Showtime.builder()
                .movie(movie)
                .startTime(startTime)
                .endTime(endTime)
                .build();
        showtimeRepository.save(showtime);
        // (Tạm bỏ qua phần tạo ghế cho DataSeeder nhẹ bớt, ta chỉ tập trung test API get phim)
    }
}