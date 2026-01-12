public enum Day {

    MONDAY("Дуйшөмбү -куну жава окуйм "),
    TUESDAY("Шейшемби-күнү англис тили сабагын окуйм"),
    WEDNESDAY("ШАРШЕМБИ — Мен машыгам."),
    THURSDAY("БЕЙШЕМБИ — Мен китеп окуйм."),
    FRIDAY("ЖУМА -Мен тапшырма аткарам."),
    SATURDAY("ИШЕМБИ -Мен эс алам."),
    SUNDAY("ЖЕКШЕМБИ -Мен үй-бүлөм менен болом.");

    private String Sentence;

    Day(String sentence) {
        Sentence = sentence;
    }

    public String getSentence() {
        return Sentence;
    }

    public void setSentence(String sentence) {
        Sentence = sentence;
    }

    @Override
    public String toString() {
        return "Day{" +
                "Sentence='" + Sentence + '\'' +
                "} " + super.toString();
    }
}
