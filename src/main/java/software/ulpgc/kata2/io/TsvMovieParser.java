package software.ulpgc.kata2.io;

import software.ulpgc.kata2.model.Movie;

public class TsvMovieParser implements MovieParser {


    @Override
    public Movie parse(String str) {
        return parse(str.split("\t"));
    }

    private Movie parse(String[] row) {
        return new Movie(row[2], toInt(row[7]));
    }

    private int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
