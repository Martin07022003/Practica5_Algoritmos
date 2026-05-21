public class Videojuego {
    private int id;
    private String titulo;
    private String fechaLanzamiento;
    private String equipo;
    private double rating;
    private String timesListed;
    private String numeroReviews;
    private String generos;
    private int plays;
    private int playing;
    private int backlogs;
    private int wishlist;

    private String campoOrdenamiento = "Plays";

    public Videojuego(int id, String titulo, String fechaLanzamiento, String equipo, double rating,
                      String timesListed, String numeroReviews, String generos, int plays, int playing, int backlogs, int wishlist) {
        this.id = id;
        this.titulo = titulo;
        this.fechaLanzamiento = fechaLanzamiento;
        this.equipo = equipo;
        this.rating = rating;
        this.timesListed = timesListed;
        this.numeroReviews = numeroReviews;
        this.generos = generos;
        this.plays = plays;
        this.playing = playing;
        this.backlogs = backlogs;
        this.wishlist = wishlist;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getFechaLanzamiento() { return fechaLanzamiento; }
    public String getEquipo() { return equipo; }
    public double getRating() { return rating; }
    public String getTimesListed() { return timesListed; }
    public String getNumeroReviews() { return numeroReviews; }
    public String getGeneros() { return generos; }
    public int getPlays() { return plays; }
    public int getPlaying() { return playing; }
    public int getBacklogs() { return backlogs; }
    public int getWishlist() { return wishlist; }

    public void establecerCampoOrdenamiento(String campo) {
        this.campoOrdenamiento = campo;
    }

    public int compararCon(Videojuego otro) {
        switch (campoOrdenamiento) {
            case "ID": return Integer.compare(this.id, otro.id);
            case "Titulo": return this.titulo.compareToIgnoreCase(otro.titulo);
            case "Release Date": return this.fechaLanzamiento.compareToIgnoreCase(otro.fechaLanzamiento);
            case "Team": return this.equipo.compareToIgnoreCase(otro.equipo);
            case "Rating": return Double.compare(this.rating, otro.rating);
            case "Times Listed": return this.timesListed.compareToIgnoreCase(otro.timesListed);
            case "Num reviews": return this.numeroReviews.compareToIgnoreCase(otro.numeroReviews);
            case "Generos": return this.generos.compareToIgnoreCase(otro.generos);
            case "Plays": return Integer.compare(this.plays, otro.plays);
            case "Playing": return Integer.compare(this.playing, otro.playing);
            case "Backlogs": return Integer.compare(this.backlogs, otro.backlogs);
            case "Wishlist": return Integer.compare(this.wishlist, otro.wishlist);
            default: return 0;
        }
    }
}
