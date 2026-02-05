import java.util.Locale;

public class ResoluçãoIdioma {
    public static void main(String[] args) {
        String idioma = Locale.getDefault().getLanguage();
        System.out.println(idioma);

    }
}
