public class MovieProgram {
    private String channelName;
    private Movie[] movies;
    private int movieCount;

    public MovieProgram(String channelName, int maxMovies) {
        this.channelName = channelName;
        this.movies = new Movie[maxMovies];
        this.movieCount = 0;
    }

    public void addMovie(String title, String genre, int duration, String[] directors) {
        if (movieCount < movies.length) {
            movies[movieCount] = this.new Movie(title, genre, duration, directors);
            movieCount++;
            System.out.println("Фільм \"" + title + "\" успішно додано до програми каналу.");
        } else {
            System.out.println("Помилка: Програма каналу повністю заповнена.");
        }
    }

    public void displayProgram() {
        System.out.println("\n--- ПРОГРАМА КАНАЛУ \"" + channelName.toUpperCase() + "\" ---");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("| %-20s | %-15s | %-10s | %-30s |\n", "Назва фільму", "Жанр", "Час (хв)", "Режисери");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (int i = 0; i < movieCount; i++) {
            movies[i].printDetails();
        }
        System.out.println("-----------------------------------------------------------------------------------------");
    }

    public void searchByGenre(String targetGenre) {
        System.out.println("\nПошук фільмів за жанром: " + targetGenre + "...");
        boolean found = false;

        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("| %-20s | %-15s | %-10s | %-30s |\n", "Назва фільму", "Жанр", "Час (хв)", "Режисери");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (int i = 0; i < movieCount; i++) {
            if (movies[i].getGenre().equalsIgnoreCase(targetGenre.trim())) {
                movies[i].printDetails();
                found = true;
            }
        }
        System.out.println("-----------------------------------------------------------------------------------------");

        if (!found) {
            System.out.println("Фільмів із заданим жанром не знайдено.");
        }
    }

    public class Movie {
        private String title;
        private String genre;
        private int duration;
        private String[] directors;

        public Movie(String title, String genre, int duration, String[] directors) {
            this.title = title;
            this.genre = genre;
            this.duration = duration;
            this.directors = directors;
        }

        public String getGenre() {
            return genre;
        }

        public void printDetails() {
            String directorsList = String.join(", ", directors);
            if (directorsList.length() > 30) {
                directorsList = directorsList.substring(0, 27) + "...";
            }
            System.out.printf("| %-20s | %-15s | %-10d | %-30s |\n", title, genre, duration, directorsList);
        }
    }
}