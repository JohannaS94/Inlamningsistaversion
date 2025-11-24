public class Main {
    public static void main(String[] args) {
        TextStatistik statistik = new TextStatistik();
        TextHanterare hanterare = new TextHanterare(statistik);
        hanterare.start();
    }
}
