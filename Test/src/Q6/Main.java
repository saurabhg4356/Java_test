package Q6;

class Movie{
	static String movieName = "Sholay";
	static int movieID = 1;
	String movieDetail = "Action";
	int rating = 9;
	
	public static void movieName() {
		System.out.println(movieName);
	}
	public static void movieID() {
		System.out.println(movieID);
	}
	public void movieDetail() {
		System.out.println(movieDetail);
	}
	public void rating() {
		System.out.println(rating);
	}
}

public class Main {
	public static void main(String[] args) {
		Movie movie = new Movie();
		System.out.println(Movie.movieID);
		System.out.println(Movie.movieName);
		System.out.println(movie.movieDetail);
		System.out.println(movie.rating);
		Movie.movieID();
		Movie.movieName();
		movie.movieDetail();
		movie.rating();
	}
	}

